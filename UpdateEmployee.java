package crudoperations;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class UpdateEmployee extends JFrame {

    private JTextField txtId, txtName, txtGender, txtSalary;

    public UpdateEmployee() {

        setTitle("UPDATE EMPLOYEE");
        setSize(900, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // -------- BACKGROUND --------
        JPanel background = new JPanel();
        background.setBackground(new Color(108, 99, 199)); // #6C63C7
        background.setLayout(null);
        setContentPane(background);

        // -------- TITLE BAR --------
        JLabel lblTitle = new JLabel("UPDATE EMPLOYEE", JLabel.CENTER);
        lblTitle.setBounds(0, 20, 900, 40);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(Color.WHITE);
        background.add(lblTitle);

        // -------- CARD --------
        JPanel card = new JPanel();
        card.setBounds(190, 80, 520, 300);
        card.setBackground(new Color(247, 247, 251)); // #F7F7FB
        card.setLayout(null);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(199, 198, 245)), // #C7C6F5
                new EmptyBorder(20, 20, 20, 20)
        ));
        background.add(card);

        // -------- LABELS --------
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);

        card.add(createLabel("Employee ID", 50, 40, labelFont));
        card.add(createLabel("Name", 50, 80, labelFont));
        card.add(createLabel("Gender", 50, 120, labelFont));
        card.add(createLabel("Salary", 50, 160, labelFont));

        // -------- TEXT FIELDS --------
        txtId = createTextField(180, 40);
        txtName = createTextField(180, 80);
        txtGender = createTextField(180, 120);
        txtSalary = createTextField(180, 160);

        card.add(txtId);
        card.add(txtName);
        card.add(txtGender);
        card.add(txtSalary);

        // -------- BUTTONS --------
        JButton btnUpdateAll = createPrimaryButton("UPDATE EMPLOYEE");
        btnUpdateAll.setBounds(150, 215, 220, 36);
        card.add(btnUpdateAll);

        JButton btnBack = createSecondaryButton("BACK");
        btnBack.setBounds(185, 260, 150, 32);
        card.add(btnBack);

        btnBack.addActionListener(e -> dispose());
    }

    private JLabel createLabel(String text, int x, int y, Font font) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 120, 25);
        lbl.setFont(font);
        lbl.setForeground(new Color(49, 46, 129)); // #312E81
        return lbl;
    }

    private JTextField createTextField(int x, int y) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, 240, 26);
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt.setBackground(Color.WHITE);
        txt.setBorder(new LineBorder(new Color(199, 198, 245)));

        txt.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                txt.setBorder(new LineBorder(new Color(79, 70, 229), 2)); // #4F46E5
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                txt.setBorder(new LineBorder(new Color(199, 198, 245)));
            }
        });

        return txt;
    }

    private JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(new Color(79, 70, 229)); // #4F46E5
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        return btn;
    }

    private JButton createSecondaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(new Color(224, 231, 255)); // #E0E7FF
        btn.setForeground(new Color(49, 46, 129));   // #312E81
        btn.setFocusPainted(false);
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UpdateEmployee().setVisible(true));
    }
}


