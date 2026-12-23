package gui;

import javax.swing.*;
import java.awt.*;

public class AdditionCalculator {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Addition Calculator");

        frame.setLayout(new GridLayout(4, 2, 10, 10));

        JLabel label1 = new JLabel("First Number:");
        JTextField number1 = new JTextField();

        JLabel label2 = new JLabel("Second Number:");
        JTextField number2 = new JTextField();

        JButton calculate = new JButton("Calculate");

        JLabel resultLabel = new JLabel("Result:");

        frame.add(label1);
        frame.add(number1);

        frame.add(label2);
        frame.add(number2);

        frame.add(calculate);
        frame.add(resultLabel);

        calculate.addActionListener(e -> {

            try {

                int a = Integer.parseInt(number1.getText());

                int b = Integer.parseInt(number2.getText());

                int result = a + b;

                resultLabel.setText("Result: " + result);

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Please enter valid numbers!"
                );
            }
        });

        frame.setSize(400, 250);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}
