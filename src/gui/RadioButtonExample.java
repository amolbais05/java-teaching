package gui;

import javax.swing.*;
import java.awt.*;

public class RadioButtonExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Radio Button");

        frame.setLayout(new FlowLayout());

        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");
        JRadioButton other = new JRadioButton("Other");

        ButtonGroup group = new ButtonGroup();

        group.add(male);
        group.add(female);
        group.add(other);

        JButton button = new JButton("Submit");

        button.addActionListener(e -> {

            if (male.isSelected())
            {
                JOptionPane.showMessageDialog(frame, "Male selected");
            }

            else if (female.isSelected())
            {
                JOptionPane.showMessageDialog(frame, "Female selected");
            }

            else if (other.isSelected())
            {
                JOptionPane.showMessageDialog(frame, "Other selected");
            }

        });

        frame.add(male);
        frame.add(female);
        frame.add(other);
        frame.add(button);

        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}