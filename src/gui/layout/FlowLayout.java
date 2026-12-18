package gui.layout;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class FlowLayout
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Flow Layout");

        frame.setLayout(new java.awt.FlowLayout());

        frame.add(new JButton("One"));
        frame.add(new JButton("Two"));
        frame.add(new JButton("Zero"));
        frame.add(new JLabel("I am label"));
        frame.add(new JColorChooser());
        frame.add(new JCheckBox("Checkbox"));

        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
