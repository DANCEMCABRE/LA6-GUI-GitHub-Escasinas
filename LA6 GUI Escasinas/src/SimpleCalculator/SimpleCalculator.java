package SimpleCalculator;

import javax.swing.*;

public class SimpleCalculator extends JFrame {

    private JPanel contentPanel;
    private JButton buttonCompute;
    private JLabel lblResult;
    private JLabel Label_operation;
    private JLabel Label_1stnum;
    private JLabel Label_2ndnum;
    private JLabel Label_result;
    private JComboBox cbOperations;
    private JTextField tfNumber1;
    private JTextField tfNumber2;
    private JPanel col1;
    private JPanel col2;
    private JPanel col3;
    private JPanel col4;

    public SimpleCalculator() {

        setContentPane(contentPanel); // ROOT PANEL

        setTitle("Simple Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 250);

        if (cbOperations.getItemCount() == 0) {
            cbOperations.addItem("+");
            cbOperations.addItem("-");
            cbOperations.addItem("*");
            cbOperations.addItem("/");
        }

        buttonCompute.addActionListener(e -> {

            try {
                double num1 = Double.parseDouble(tfNumber1.getText());
                double num2 = Double.parseDouble(tfNumber2.getText());
                String op = cbOperations.getSelectedItem().toString();

                double result = 0;

                switch (op) {
                    case "+" -> result = num1 + num2;
                    case "-" -> result = num1 - num2;
                    case "*" -> result = num1 * num2;
                    case "/" -> {
                        if (num2 == 0) {
                            JOptionPane.showMessageDialog(this, "Cannot divide by zero!");
                            return;
                        }
                        result = num1 / num2;
                    }
                }

                lblResult.setText(String.valueOf(result));

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
            }
        });

        setVisible(true);
    }

    static void main() {
        new SimpleCalculator();
    }
}
