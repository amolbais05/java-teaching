package gui.layout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class GridLayout
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Grid Layout");

        frame.setLayout(new java.awt.GridLayout(3,2, 8,8));

        for (int i = 1; i <= 10 ; i++)
        {
            frame.add(new JButton("Button : " + i));
        }


        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);

    }
}
