package gui;

import javax.swing.*;
import java.awt.*;

public class CheckBoxExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Checkbox Example");

        frame.setLayout(new FlowLayout());

        JCheckBox java = new JCheckBox("Java");
        JCheckBox python = new JCheckBox("Python");
        JCheckBox cpp = new JCheckBox("C++");

        JButton button = new JButton("Submit");

        button.addActionListener(e -> {

            String selected = "Selected: ";

            if (java.isSelected())
            {
                selected += "Java ";
            }

            if (python.isSelected())
            {
                selected += "Python ";
            }

            if (cpp.isSelected())
            {
                selected += "C++ ";
            }

            JOptionPane.showMessageDialog(frame, selected);
        });

        frame.add(java);
        frame.add(python);
        frame.add(cpp);
        frame.add(button);

        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}