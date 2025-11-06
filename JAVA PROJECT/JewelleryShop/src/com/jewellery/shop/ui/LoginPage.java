package com.jewellery.shop.ui;

import com.jewellery.shop.AppState;
import com.jewellery.shop.Router;

import javax.swing.*;
import java.awt.*;

public class LoginPage extends JPanel {
    public LoginPage(Router router, AppState state) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Login", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        JTextField user = new JTextField("admin", 15);
        JPasswordField pass = new JPasswordField("admin", 15);
        JButton login = new JButton("Login");

        gbc.gridx=0; gbc.gridy=0; gbc.gridwidth=2; add(title, gbc);
        gbc.gridwidth=1; gbc.gridy=1; add(new JLabel("Username"), gbc);
        gbc.gridx=1; add(user, gbc);
        gbc.gridx=0; gbc.gridy=2; add(new JLabel("Password"), gbc);
        gbc.gridx=1; add(pass, gbc);
        gbc.gridx=0; gbc.gridy=3; gbc.gridwidth=2; add(login, gbc);

        login.addActionListener(e -> {
            String u = user.getText().trim();
            String p = new String(pass.getPassword());
            if ("admin".equals(u) && "admin".equals(p)) {
                router.go("home");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
