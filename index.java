package crudoperations;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class index extends JFrame {

    private static final long serialVersionUID = 1L;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                index frame = new index();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public index() {

        setTitle("Employee Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 420);
        setLocationRelativeTo(null); // center screen

        // ===== Gradient Background Panel =====
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(72, 61, 139),     // Dark Slate Blue
                        0, getHeight(), new Color(123, 104, 238) // Medium Slate Blue
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        gradientPanel.setLayout(null);
        setContentPane(gradientPanel);

        // ===== TITLE =====
        JLabel lblTitle = new JLabel("Employee Management System", JLabel.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(80, 25, 440, 35);
        gradientPanel.add(lblTitle);

        // ===== BUTTON FONT =====
        Font btnFont = new Font("Segoe UI", Font.BOLD, 14);

        // ===== BUTTON COLOR =====
        Color btnColor = new Color(255, 255, 255, 220); // soft white
        Color textColor = new Color(72, 61, 139);

        // ===== ADD EMPLOYEE =====
        JButton btnAdd = createButton("Add Employee", btnFont, btnColor, textColor);
        btnAdd.setBounds(80, 100, 200, 45);
        gradientPanel.add(btnAdd);
        btnAdd.addActionListener(e -> {
            new AddEmployee().setVisible(true);
            dispose();
        });

        // ===== GET EMPLOYEE =====
        JButton btnGet = createButton("Get Employee", btnFont, btnColor, textColor);
        btnGet.setBounds(320, 100, 200, 45);
        gradientPanel.add(btnGet);
        btnGet.addActionListener(e -> {
            new getemployee().setVisible(true);
            dispose();
        });

        // ===== GET ALL =====
        JButton btnGetAll = createButton("Get All Employees", btnFont, btnColor, textColor);
        btnGetAll.setBounds(80, 170, 200, 45);
        gradientPanel.add(btnGetAll);
        btnGetAll.addActionListener(e -> {
            new getAll().setVisible(true);
            dispose();
        });

        // ===== UPDATE =====
        JButton btnUpdate = createButton("Update Employee", btnFont, btnColor, textColor);
        btnUpdate.setBounds(320, 170, 200, 45);
        gradientPanel.add(btnUpdate);
        btnUpdate.addActionListener(e -> {
            new UpdateEmployee().setVisible(true);
            dispose();
        });

        // ===== DELETE =====
        JButton btnDelete = createButton("Delete Employee", btnFont,
                new Color(255, 99, 132), Color.WHITE);
        btnDelete.setBounds(200, 240, 200, 45);
        gradientPanel.add(btnDelete);
        btnDelete.addActionListener(e -> {
            new DeleteEmployee().setVisible(true);
            dispose();
        });

        // ===== FOOTER =====
        JLabel footer = new JLabel("Java Swing • JDBC • MySQL", JLabel.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footer.setForeground(new Color(230, 230, 250));
        footer.setBounds(200, 330, 200, 20);
        gradientPanel.add(footer);
    }

    // ===== BUTTON CREATOR METHOD =====
    private JButton createButton(String text, Font font, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(font);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return btn;
    }
}


