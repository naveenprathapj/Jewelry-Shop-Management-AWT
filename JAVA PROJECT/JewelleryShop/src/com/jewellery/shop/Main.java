 package com.jewellery.shop;

import com.jewellery.shop.storage.FileHandler;
import com.jewellery.shop.ui.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().start());
    }

    private void start() {
        JFrame frame = new JFrame("Jewellery Shop Management System");
        frame.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        frame.setSize(1000, 650);
        frame.setLocationRelativeTo(null);

        CardLayout cardLayout = new CardLayout();
        JPanel root = new JPanel(cardLayout);

        AppState state = FileHandler.load();
        Router router = new Router() {
            @Override
            public void go(String name) { cardLayout.show(root, name); }
        };

        LoginPage login = new LoginPage(router, state);
        HomePage home = new HomePage(router, state);
        ManageProducts manageProducts = new ManageProducts(router, state);
        BillingPage billingPage = new BillingPage(router, state);
        ReportPage reportPage = new ReportPage(router, state);

        root.add(login, "login");
        root.add(home, "home");
        root.add(manageProducts, "manage");
        root.add(billingPage, "billing");
        root.add(reportPage, "reports");

        frame.setContentPane(root);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int res = JOptionPane.showConfirmDialog(frame, "Save and exit?", "Exit", JOptionPane.YES_NO_OPTION);
                if (res == JOptionPane.YES_OPTION) {
                    FileHandler.save(state);
                    frame.dispose();
                    System.exit(0);
                }
            }
        });

        frame.setVisible(true);
        router.go("login");
    }
}
