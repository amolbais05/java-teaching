package gui.layout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;

public class BorderLayout
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Border Layout");

        frame.setLayout(new java.awt.BorderLayout());

        frame.add(new JButton("One"), java.awt.BorderLayout.NORTH);
        frame.add(new JButton("Two"), java.awt.BorderLayout.SOUTH);
        frame.add(new JButton("Zero"), java.awt.BorderLayout.EAST);
        frame.add(new JButton("four"), java.awt.BorderLayout.WEST);
        frame.add(new JTextArea(), java.awt.BorderLayout.CENTER);


        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
