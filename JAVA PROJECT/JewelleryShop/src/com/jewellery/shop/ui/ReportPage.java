package com.jewellery.shop.ui;

import com.jewellery.shop.AppState;
import com.jewellery.shop.Router;

import javax.swing.*;
import java.awt.*;

public class ReportPage extends JPanel {
    private final AppState state;
    private final JLabel sales;
    private final JLabel stock;

    public ReportPage(Router router, AppState state) {
        this.state = state;
        setLayout(new BorderLayout());
        JLabel title = new JLabel("Reports", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(2,2,10,10));
        center.add(new JLabel("Total Sales:"));
        sales = new JLabel("0.0");
        center.add(sales);
        center.add(new JLabel("Total Stock Value:"));
        stock = new JLabel("0.0");
        center.add(stock);

        JButton refresh = new JButton("Refresh");
        JButton back = new JButton("Back");
        JPanel bottom = new JPanel(); bottom.add(refresh); bottom.add(back);

        add(center, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        refresh.addActionListener(e -> update());
        back.addActionListener(e -> router.go("home"));

        update();
    }

    private void update() {
        sales.setText(String.valueOf(state.totalSales()));
        stock.setText(String.valueOf(state.totalStockValue()));
    }
}
