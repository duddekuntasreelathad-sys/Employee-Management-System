package crudoperations;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class AddEmployee extends JFrame {

    private JTextField txtId, txtName, txtGender, txtSalary;

    private static final String URL =
            "jdbc:mysql://localhost:3306/employee_data_mangement";
    private static final String USER = "root";
    private static final String PASS = "sree@122";

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new AddEmployee().setVisible(true));
    }

    public AddEmployee() {

        setTitle("Add Employee");
        setSize(550, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel background = new JPanel();
        background.setBackground(new Color(108, 99, 199)); // #6C63C7
        background.setLayout(null);
        setContentPane(background);

        JLabel title = new JLabel("ADD EMPLOYEE", JLabel.CENTER);
        title.setBounds(140, 15, 260, 30);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        background.add(title);

        JPanel card = new JPanel();
        card.setBounds(70, 60, 400, 280);
        card.setLayout(null);
        card.setBackground(new Color(247, 247, 251)); // #F7F7FB
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(199, 198, 245)), // #C7C6F5
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));
        background.add(card);

        addLabel(card, "Employee ID", 40, 30);
        txtId = addTextField(card, 150, 30);

        addLabel(card, "Name", 40, 65);
        txtName = addTextField(card, 150, 65);

        addLabel(card, "Gender", 40, 100);
        txtGender = addTextField(card, 150, 100);

        addLabel(card, "Salary", 40, 135);
        txtSalary = addTextField(card, 150, 135);

        JButton btnAdd = new JButton("ADD EMPLOYEE");
        btnAdd.setBounds(110, 180, 180, 32);
        btnAdd.setBackground(new Color(79, 70, 229)); // #4F46E5
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnAdd.setFocusPainted(false);
        card.add(btnAdd);

        JButton btnBack = new JButton("BACK");
        btnBack.setBounds(140, 220, 120, 32);
        btnBack.setBackground(new Color(224, 231, 255)); // #E0E7FF
        btnBack.setForeground(new Color(49, 46, 129));   // #312E81
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnBack.setFocusPainted(false);
        card.add(btnBack);

        btnAdd.addActionListener((ActionEvent e) -> addEmployee());
        btnBack.addActionListener(e -> {
            new index().setVisible(true);
            dispose();
        });
    }

    private void addLabel(JPanel panel, String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 100, 20);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(new Color(49, 46, 129)); // #312E81
        panel.add(lbl);
    }

    private JTextField addTextField(JPanel panel, int x, int y) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, 200, 26);
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt.setBackground(Color.WHITE);
        txt.setBorder(new LineBorder(new Color(199, 198, 245))); // #C7C6F5

        txt.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                txt.setBorder(new LineBorder(new Color(79, 70, 229), 2)); // #4F46E5
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                txt.setBorder(new LineBorder(new Color(199, 198, 245)));
            }
        });

        panel.add(txt);
        return txt;
    }

    private void addEmployee() {

        if (txtId.getText().isEmpty()
                || txtName.getText().isEmpty()
                || txtGender.getText().isEmpty()
                || txtSalary.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        String sql = "INSERT INTO employee (`Enter id`, `Enter name`, `Enter gender`, `Enter salary`) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(txtId.getText()));
            ps.setString(2, txtName.getText());
            ps.setString(3, txtGender.getText());
            ps.setDouble(4, Double.parseDouble(txtSalary.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Employee added successfully");

            txtId.setText("");
            txtName.setText("");
            txtGender.setText("");
            txtSalary.setText("");

        } catch (SQLIntegrityConstraintViolationException ex) {
            JOptionPane.showMessageDialog(this, "Employee ID already exists");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
