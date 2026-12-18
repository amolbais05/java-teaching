package gui;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class InputExample
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("User Input");

        frame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Enter your name:");
        JLabel afterClickLabel = new JLabel("Waiting for click...");


        JTextField textField = new JTextField(15);
        textField.setToolTipText("this textfield is for input");

        JButton button = new JButton("Submit");
        button.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                String text = textField.getText();
                afterClickLabel.setText(text);
            }
        });


        frame.add(label);
        frame.add(textField);
        frame.add(button);
        frame.add(afterClickLabel);


        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
