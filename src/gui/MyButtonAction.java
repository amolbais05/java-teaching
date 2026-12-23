package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLabel;
import javax.swing.JTextField;

public class MyButtonAction implements ActionListener
{
    JTextField textField;
    JLabel label;

    MyButtonAction(JTextField textField, JLabel label)
    {
        this.label = label;
        this.textField = textField;
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        String text = textField.getText();
        label.setText(text);
    }
}
