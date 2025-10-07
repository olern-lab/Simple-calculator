package vu.calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    private final JTextField txtResult;
    private final JTextField txtFirst;
    private final JTextField txtSecond;
    private final JButton btnAdd;
    private final JButton btnSub;
    private final JButton btnMul;
    private final JButton btnDiv;
    private final JButton btnClear;

    public Calculator() {
        // Frame settings
        setTitle("SIMPLIFIED VU CALCULATOR");
        setSize(500, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(180, 190, 255)); // light purple background

        // Title
        JLabel lblTitle = new JLabel("SIMPLIFIED VU CALCULATOR", JLabel.CENTER);
        lblTitle.setFont(new Font("TimesNewRoman", Font.BOLD, 22));
        lblTitle.setBounds(50, 10, 400, 30);
        add(lblTitle);

        // Labels
        JLabel lblResult = new JLabel("Results:");
        lblResult.setFont(new Font("TimesNewRoman", Font.PLAIN, 16));
        lblResult.setBounds(50, 60, 150, 25);
        add(lblResult);

        JLabel lblFirst = new JLabel("First Number:");
        lblFirst.setFont(new Font("TimesNewRoman", Font.PLAIN, 16));
        lblFirst.setBounds(50, 110, 150, 25);
        add(lblFirst);

        JLabel lblSecond = new JLabel("Second Number:");
        lblSecond.setFont(new Font("TimesNewRoman", Font.PLAIN, 16));
        lblSecond.setBounds(50, 160, 150, 25);
        add(lblSecond);

        // Text fields
        txtResult = new JTextField();
        txtResult.setBounds(200, 60, 200, 25);
        txtResult.setEditable(false);
        add(txtResult);

        txtFirst = new JTextField();
        txtFirst.setBounds(200, 110, 200, 25);
        add(txtFirst);

        txtSecond = new JTextField();
        txtSecond.setBounds(200, 160, 200, 25);
        add(txtSecond);

        // Buttons
        btnAdd = new JButton("+");
        btnAdd.setBounds(100, 220, 60, 30);
        add(btnAdd);

        btnSub = new JButton("-");
        btnSub.setBounds(170, 220, 60, 30);
        add(btnSub);

        btnMul = new JButton("*");
        btnMul.setBounds(240, 220, 60, 30);
        add(btnMul);

        btnDiv = new JButton("/");
        btnDiv.setBounds(310, 220, 60, 30);
        add(btnDiv);

        btnClear = new JButton("Clear");
        btnClear.setBounds(380, 220, 80, 30);
        add(btnClear);

        // Footer
        JLabel lblDesign = new JLabel("Design By: Olern");
        lblDesign.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblDesign.setBounds(50, 320, 200, 25);
        add(lblDesign);

        JLabel lblCopy = new JLabel("@ 2025 Copyright");
        lblCopy.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblCopy.setBounds(340, 320, 150, 25);
        add(lblCopy);

        // Event handling
        btnAdd.addActionListener(this);
        btnSub.addActionListener(this);
        btnMul.addActionListener(this);
        btnDiv.addActionListener(this);
        btnClear.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double num1 = Double.parseDouble(txtFirst.getText());
            double num2 = Double.parseDouble(txtSecond.getText());
            double result = 0;

            if (e.getSource() == btnAdd) {
                result = num1 + num2;
            } else if (e.getSource() == btnSub) {
                result = num1 - num2;
            } else if (e.getSource() == btnMul) {
                result = num1 * num2;
            } else if (e.getSource() == btnDiv) {
                if (num2 == 0) {
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                result = num1 / num2;
            }

            txtResult.setText(String.valueOf(result));

        } catch (NumberFormatException ex) {
            if (e.getSource() != btnClear)
                JOptionPane.showMessageDialog(this, "Please enter valid numbers!", "Input Error", JOptionPane.WARNING_MESSAGE);
        }

        if (e.getSource() == btnClear) {
            txtFirst.setText("");
            txtSecond.setText("");
            txtResult.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}
