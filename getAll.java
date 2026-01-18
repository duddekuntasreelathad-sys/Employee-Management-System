package crudoperations;

import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class getAll extends JFrame {

    private JTable table;

    private static final String URL =
            "jdbc:mysql://localhost:3306/employee_data_mangement";
    private static final String USER = "root";
    private static final String PASS = "sree@122";

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new getAll().setVisible(true));
    }

    public getAll() {

        setTitle("Get All Employees");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel background = new JPanel();
        background.setBackground(new Color(108, 99, 199)); // #6C63C7
        background.setLayout(null);
        setContentPane(background);

        JLabel title = new JLabel("ALL EMPLOYEES", JLabel.CENTER);
        title.setBounds(200, 15, 300, 30);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        background.add(title);

        JPanel card = new JPanel();
        card.setBounds(50, 60, 600, 300);
        card.setLayout(new BorderLayout());
        card.setBackground(new Color(247, 247, 251)); // #F7F7FB
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(199, 198, 245)), // #C7C6F5
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));
        background.add(card);

        table = new JTable();
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(24);
        table.setGridColor(new Color(199, 198, 245));
        table.setSelectionBackground(new Color(224, 231, 255));
        table.setSelectionForeground(new Color(49, 46, 129));

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(79, 70, 229)); // #4F46E5
        header.setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new LineBorder(new Color(199, 198, 245)));
        card.add(scrollPane, BorderLayout.CENTER);

        JButton btnBack = new JButton("BACK");
        btnBack.setBounds(290, 375, 120, 32);
        btnBack.setBackground(new Color(224, 231, 255)); // #E0E7FF
        btnBack.setForeground(new Color(49, 46, 129));   // #312E81
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnBack.setFocusPainted(false);
        background.add(btnBack);

        btnBack.addActionListener(e -> {
            new index().setVisible(true);
            dispose();
        });

        loadEmployeeData();
    }

    private void loadEmployeeData() {

        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "Employee ID", "Name", "Gender", "Salary"
        });

        String sql =
                "SELECT `Enter id`, `Enter name`, `Enter gender`, `Enter salary` FROM employee";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("Enter id"),
                        rs.getString("Enter name"),
                        rs.getString("Enter gender"),
                        rs.getDouble("Enter salary")
                });
            }

            table.setModel(model);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
