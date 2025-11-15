package NumberCounter;

import javax.swing.*;

public class NumberCounter extends JFrame {

    private JButton decreaseButton;
    private JButton increaseButton;
    private JLabel countLabel;
    private JPanel countPanel;
    private JPanel contentPanel;

    public NumberCounter() {

        setContentPane(contentPanel);

        setTitle("Number Counter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);

        increaseButton.addActionListener(e -> {
            int current = Integer.parseInt(countLabel.getText());
            countLabel.setText(String.valueOf(current + 1));
        });

        decreaseButton.addActionListener(e -> {
            int current = Integer.parseInt(countLabel.getText());
            countLabel.setText(String.valueOf(current - 1));
        });

        setVisible(true);
    }

    static void main() {
        new NumberCounter();
    }
}
