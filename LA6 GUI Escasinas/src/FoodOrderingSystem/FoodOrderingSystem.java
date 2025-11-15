package FoodOrderingSystem;

import javax.swing.*;
import java.awt.event.ItemEvent;

public class FoodOrderingSystem extends JFrame {

    private JPanel contentPanel;
    private JPanel contentLeft;
    private JLabel Label_Food;
    private JCheckBox cPizza;
    private JLabel Price_pizza;
    private JCheckBox cBurger;
    private JLabel Price_burger;
    private JCheckBox cFries;
    private JLabel Price_fries;
    private JCheckBox cSoftDrinks;
    private JLabel Price_soft_drinks;
    private JCheckBox cTea;
    private JLabel Price_tea;
    private JCheckBox cSundae;
    private JLabel Price_sundae;
    private JPanel contentRight;
    private JLabel Label_Discounts;
    private JRadioButton rbNone;
    private JRadioButton rb5;
    private JRadioButton rb10;
    private JRadioButton rb15;
    private JButton btnOrder;

    private double total = 0;
    private double totalDiscount = 0;

    public FoodOrderingSystem() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Food Ordering System");
        setResizable(false);
        add(contentPanel);

        setupListeners();

        pack();
        setVisible(true);
    }

    private void setupListeners() {
        cPizza.addItemListener(e -> updateTotal(e, 100));
        cBurger.addItemListener(e -> updateTotal(e, 80));
        cFries.addItemListener(e -> updateTotal(e, 65));
        cSoftDrinks.addItemListener(e -> updateTotal(e, 55));
        cTea.addItemListener(e -> updateTotal(e, 50));
        cSundae.addItemListener(e -> updateTotal(e, 40));

        ButtonGroup discount = new ButtonGroup();
        discount.add(rbNone);
        discount.add(rb5);
        discount.add(rb10);
        discount.add(rb15);

        rbNone.addItemListener(e -> updateDiscount(e, 0));
        rb5.addItemListener(e -> updateDiscount(e, 0.05));
        rb10.addItemListener(e -> updateDiscount(e, 0.1));
        rb15.addItemListener(e -> updateDiscount(e, 0.15));

        btnOrder.addActionListener(e -> {
            double finalCost = total - (total * totalDiscount);
            JOptionPane.showMessageDialog(
                    this,
                    "The total price is Php " + String.format("%.2f", finalCost),
                    "Total Cost",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });
    }

    private void updateTotal(ItemEvent e, double price) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            total += price;
        } else {
            total -= price;
        }
    }

    private void updateDiscount(ItemEvent e, double discount) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            totalDiscount = discount;
        }
    }

    static void main() {
        new FoodOrderingSystem();
    }
}
