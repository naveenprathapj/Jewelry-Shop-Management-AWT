package com.jewellery.shop.ui;

import com.jewellery.shop.AppState;
import com.jewellery.shop.Router;
import com.jewellery.shop.models.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ManageProducts extends JPanel {
    private final AppState state;
    private final DefaultTableModel model;
    private final JTable table;

    public ManageProducts(Router router, AppState state) {
        this.state = state;
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Manage Products", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(new Object[]{"Name","Type","Weight(g)","Price","Qty"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        refreshTable();
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(2, 6, 6, 6));
        JTextField name = new JTextField();
        JTextField type = new JTextField();
        JSpinner weight = new JSpinner(new SpinnerNumberModel(1.0, 0.0, 100000.0, 0.1));
        JSpinner price = new JSpinner(new SpinnerNumberModel(100.0, 0.0, 1_000_000.0, 1.0));
        JSpinner qty = new JSpinner(new SpinnerNumberModel(1, 0, 1_000_000, 1));
        JButton addBtn = new JButton("Add");
        JButton delBtn = new JButton("Delete");
        JButton backBtn = new JButton("Back");

        form.add(new JLabel("Name")); form.add(new JLabel("Type")); form.add(new JLabel("Weight")); form.add(new JLabel("Price")); form.add(new JLabel("Qty")); form.add(new JLabel(""));
        form.add(name); form.add(type); form.add(weight); form.add(price); form.add(qty); form.add(addBtn);

        JPanel bottom = new JPanel(new BorderLayout());
        JPanel right = new JPanel(); right.add(delBtn); right.add(backBtn);
        bottom.add(form, BorderLayout.CENTER);
        bottom.add(right, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            String n = name.getText().trim();
            String t = type.getText().trim();
            double w = ((Number)weight.getValue()).doubleValue();
            double p = ((Number)price.getValue()).doubleValue();
            int q = ((Number)qty.getValue()).intValue();
            if (n.isEmpty()) { JOptionPane.showMessageDialog(this, "Name required"); return; }
            state.getProducts().add(new Product(n, t, w, p, q));
            refreshTable();
            name.setText(""); type.setText(""); weight.setValue(1.0); price.setValue(100.0); qty.setValue(1);
        });

        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row to delete"); return; }
            String prodName = (String) model.getValueAt(row, 0);
            state.getProducts().removeIf(p -> p.getName().equals(prodName));
            refreshTable();
        });

        backBtn.addActionListener(e -> router.go("home"));
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Product p : state.getProducts()) {
            model.addRow(new Object[]{p.getName(), p.getType(), p.getWeight(), p.getPrice(), p.getQuantity()});
        }
    }
}
