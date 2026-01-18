package crudoperations;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class getemployee extends JFrame {

    private JTextField txtId;
    private JTextArea result;

    private static final String URL =
            "jdbc:mysql://localhost:3306/employee_data_mangement";
    private static final String USER = "root";
    private static final String PASS = "sree@122";

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new getemployee().setVisible(true));
    }

    public getemployee() {

        setTitle("Get Employee");
        setSize(550, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel background = new JPanel();
        background.setBackground(new Color(108, 99, 199)); // #6C63C7
        background.setLayout(null);
        setContentPane(background);

        JLabel title = new JLabel("GET EMPLOYEE", JLabel.CENTER);
        title.setBounds(140, 15, 260, 30);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        background.add(title);

        JPanel card = new JPanel();
        card.setBounds(70, 60, 400, 260);
        card.setLayout(null);
        card.setBackground(new Color(247, 247, 251)); // #F7F7FB
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(199, 198, 245)), // #C7C6F5
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));
        background.add(card);

        JLabel lblId = new JLabel("Employee ID");
        lblId.setBounds(40, 30, 100, 20);
        lblId.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblId.setForeground(new Color(49, 46, 129)); // #312E81
        card.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(150, 30, 200, 26);
        txtId.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtId.setBackground(Color.WHITE);
        txtId.setBorder(new LineBorder(new Color(199, 198, 245))); // #C7C6F5
        txtId.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                txtId.setBorder(new LineBorder(new Color(79, 70, 229), 2)); // #4F46E5
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                txtId.setBorder(new LineBorder(new Color(199, 198, 245)));
            }
        });
        card.add(txtId);

        JButton btnGet = new JButton("GET");
        btnGet.setBounds(120, 70, 160, 32);
        btnGet.setBackground(new Color(79, 70, 229)); // #4F46E5
        btnGet.setForeground(Color.WHITE);
        btnGet.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnGet.setFocusPainted(false);
        card.add(btnGet);

        result = new JTextArea();
        result.setEditable(false);
        result.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        result.setBackground(Color.WHITE);
        result.setBorder(new LineBorder(new Color(199, 198, 245)));
        result.setBounds(40, 120, 310, 80);
        card.add(result);

        JButton btnBack = new JButton("BACK");
        btnBack.setBounds(140, 210, 120, 32);
        btnBack.setBackground(new Color(224, 231, 255)); // #E0E7FF
        btnBack.setForeground(new Color(49, 46, 129));   // #312E81
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnBack.setFocusPainted(false);
        card.add(btnBack);

        btnGet.addActionListener((ActionEvent e) -> getEmployee());
        btnBack.addActionListener(e -> {
            new index().setVisible(true);
            dispose();
        });
    }

    private void getEmployee() {

        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Employee ID");
            return;
        }

        String sql = "SELECT * FROM employee WHERE `Enter id` = ?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(txtId.getText()));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                result.setText(
                        "ID : " + rs.getInt("Enter id") + "\n" +
                        "Name : " + rs.getString("Enter name") + "\n" +
                        "Gender : " + rs.getString("Enter gender") + "\n" +
                        "Salary : " + rs.getDouble("Enter salary")
                );
            } else {
                result.setText("Employee not found");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}

