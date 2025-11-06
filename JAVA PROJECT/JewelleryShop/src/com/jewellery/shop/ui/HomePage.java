package com.jewellery.shop.ui;

import com.jewellery.shop.AppState;
import com.jewellery.shop.Router;

import javax.swing.*;
import java.awt.*;

public class HomePage extends JPanel {
    public HomePage(Router router, AppState state) {
        setLayout(new BorderLayout());
        JLabel title = new JLabel("Home", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        add(title, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 2, 16, 16));
        JButton manage = new JButton("Manage Products");
        JButton billing = new JButton("Billing");
        JButton reports = new JButton("Reports");
        JButton exit = new JButton("Save & Exit");

        grid.add(manage); grid.add(billing); grid.add(reports); grid.add(exit);
        add(grid, BorderLayout.CENTER);

        manage.addActionListener(e -> router.go("manage"));
        billing.addActionListener(e -> router.go("billing"));
        reports.addActionListener(e -> router.go("reports"));
        exit.addActionListener(e -> {
            Window window = SwingUtilities.getWindowAncestor(this);
            if (window != null) {
                window.dispatchEvent(new java.awt.event.WindowEvent(window, java.awt.event.WindowEvent.WINDOW_CLOSING));
            }
        });
    }
}
