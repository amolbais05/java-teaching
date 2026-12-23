package gui.applet;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JApplet;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class StudentApplet extends JFrame
{
    public static void main(String[] args)
    {
        StudentApplet app = new StudentApplet();

        app.setTitle("Student Registration");
        app.setSize(400, 250);
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        app.setVisible(true);
    }

    public StudentApplet()
    {

        setLayout(new FlowLayout());

        JLabel title = new JLabel("Student Registration");
        JLabel nameLabel = new JLabel("Enter Name:");

        JTextField nameField = new JTextField(15);

        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        String courses[] = {"BCA", "MCA", "B.Tech"};

        JComboBox<String> course =
            new JComboBox<>(courses);

        JButton submit = new JButton("Submit");

        add(title);
        add(nameLabel);
        add(nameField);
        add(male);
        add(female);
        add(course);
        add(submit);

        submit.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                String name = nameField.getText();
                String selectedCourse =
                    (String) course.getSelectedItem();

                JOptionPane.showMessageDialog(
                    null,
                    "Welcome " + name +
                        "\nCourse: " + selectedCourse
                );
            }
        });
    }
}
