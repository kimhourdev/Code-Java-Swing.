import javax.swing.*;
import java.awt.event.*;

public class ButtonExample {
    public static void main(String[] args){
        JFrame frame = new JFrame("Button Example");
        JButton button = new JButton ("Click Me!");

        button.setBounds(50, 100, 95, 30);
        button.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                JOptionPane.showMessageDialog(frame, "Button Clicked");
            }
        });
        frame.add(button);
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.setVisible(true);
    }
}
