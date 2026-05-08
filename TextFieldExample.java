import javax.swing.*;
import java.awt.*;

public class TextFieldExample {
    public static void main (String [] args){
        JFrame frame = new JFrame("Text Field Example");
        JTextField textField = new JTextField();
        textField.setBounds(50, 20, 200,30);
        JTextArea textArea = new JTextArea();
        textArea.setBounds(50, 100, 200, 100);

        frame.add(textField);
        frame.add(textArea);
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.setVisible(true);
    }
}
