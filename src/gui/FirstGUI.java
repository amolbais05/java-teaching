package gui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class FirstGUI
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("My First GUI");

        JLabel label = new JLabel("Welcome to my application");

        JButton button = new JButton("Click me");

        frame.add(label);
        frame.add(button);
        button.addMouseListener(new MyMouseActionListener());

        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }
}
