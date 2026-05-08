import javax.swing.*;
import java.awt.*;

public class MultipleComponentsExample {
    public static void main (String[] args){
        JFrame frame = new JFrame("Multiple Components Example ");

        JLabel label = new JLabel ("Enter name:");
        label.setBounds(50, 50, 100, 30);

        JTextField textField = new JTextField();
        textField.setBounds(150, 50, 150, 30);

        JButton button = new JButton("Submit");
        button.setBounds(50, 100, 95, 30);

        button.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Name: " + textField.getText()));

        frame.add(label);
        frame.add(textField);
        frame.add(button);
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.setVisible(true);

    }
}
