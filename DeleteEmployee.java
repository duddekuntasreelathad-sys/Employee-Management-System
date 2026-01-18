package crudoperations;

import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class DeleteEmployee extends JFrame {

    private JTextField txtId;

    private static final String URL =
            "jdbc:mysql://localhost:3306/employee_data_mangement";
    private static final String USER = "root";
    private static final String PASS = "sree@122";

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new DeleteEmployee().setVisible(true));
    }

    public DeleteEmployee() {

        setTitle("Delete Employee");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel background = new JPanel();
        background.setBackground(new Color(108, 99, 199)); // #6C63C7
        background.setLayout(null);
        setContentPane(background);

        JLabel title = new JLabel("DELETE EMPLOYEE", JLabel.CENTER);
        title.setBounds(120, 15, 260, 30);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        background.add(title);

        JPanel card = new JPanel();
        card.setBounds(60, 60, 360, 180);
        card.setLayout(null);
        card.setBackground(new Color(247, 247, 251)); // #F7F7FB
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(199, 198, 245)), // #C7C6F5
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));
        background.add(card);

        JLabel lblId = new JLabel("Employee ID");
        lblId.setBounds(40, 40, 100, 20);
        lblId.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblId.setForeground(new Color(49, 46, 129)); // #312E81
        card.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(150, 40, 160, 26);
        txtId.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtId.setBackground(Color.WHITE);
        txtId.setBorder(new LineBorder(new Color(199, 198, 245)));

        txtId.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                txtId.setBorder(new LineBorder(new Color(79, 70, 229), 2)); // #4F46E5
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                txtId.setBorder(new LineBorder(new Color(199, 198, 245)));
            }
        });
        card.add(txtId);

        JButton btnDelete = new JButton("DELETE");
        btnDelete.setBounds(60, 100, 110, 32);
        btnDelete.setBackground(new Color(251, 113, 133)); // Soft red #FB7185
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnDelete.setFocusPainted(false);
        card.add(btnDelete);

        JButton btnBack = new JButton("BACK");
        btnBack.setBounds(200, 100, 110, 32);
        btnBack.setBackground(new Color(224, 231, 255)); // #E0E7FF
        btnBack.setForeground(new Color(49, 46, 129));   // #312E81
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnBack.setFocusPainted(false);
        card.add(btnBack);

        btnDelete.addActionListener(e -> deleteEmployee());
        btnBack.addActionListener(e -> {
            new index().setVisible(true);
            dispose();
        });
    }

    private void deleteEmployee() {

        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Employee ID");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this employee?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        String sql = "DELETE FROM employee WHERE `Enter id`=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(txtId.getText()));
            int rows = ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    rows > 0 ? "Employee deleted successfully" : "Employee not found"
            );

            txtId.setText("");

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}

