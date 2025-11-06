package com.jewellery.shop.ui;

import com.jewellery.shop.AppState;
import com.jewellery.shop.Router;
import com.jewellery.shop.models.Bill;
import com.jewellery.shop.models.Product;

import javax.swing.*;
import java.awt.*;

public class BillingPage extends JPanel {
    private final AppState state;
    private final JComboBox<Product> productCombo;
    private final JSpinner qtySpinner;
    private final JLabel totalLabel;

    public BillingPage(Router router, AppState state) {
        this.state = state;
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Billing", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        add(title, BorderLayout.NORTH);

        productCombo = new JComboBox<>(state.getProducts().toArray(new Product[0]));
        qtySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 1_000, 1));
        totalLabel = new JLabel("Total: 0.0");

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        form.add(new JLabel("Product")); form.add(productCombo);
        form.add(new JLabel("Quantity")); form.add(qtySpinner);
        JButton calcBtn = new JButton("Calculate");
        form.add(calcBtn); form.add(totalLabel);

        JPanel bottom = new JPanel();
        JButton addBill = new JButton("Add Bill");
        JButton back = new JButton("Back");
        bottom.add(addBill); bottom.add(back);

        add(form, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        calcBtn.addActionListener(e -> updateTotal());
        addBill.addActionListener(e -> createBill());
        back.addActionListener(e -> router.go("home"));
    }

    private void updateTotal() {
        Product p = (Product) productCombo.getSelectedItem();
        if (p == null) { totalLabel.setText("Total: 0.0"); return; }
        int q = ((Number)qtySpinner.getValue()).intValue();
        totalLabel.setText("Total: " + (p.getPrice() * q));
    }

    private void createBill() {
        Product p = (Product) productCombo.getSelectedItem();
        if (p == null) { JOptionPane.showMessageDialog(this, "No product selected"); return; }
        int q = ((Number)qtySpinner.getValue()).intValue();
        if (q > p.getQuantity()) {
            JOptionPane.showMessageDialog(this, "Insufficient stock");
            return;
        }
        p.setQuantity(p.getQuantity() - q);
        state.getBills().add(new Bill(p.getName(), q, p.getPrice()));
        JOptionPane.showMessageDialog(this, "Bill added");
        // refresh combo model to reflect stock changes
        productCombo.setModel(new DefaultComboBoxModel<>(state.getProducts().toArray(new Product[0])));
        updateTotal();
    }
}
