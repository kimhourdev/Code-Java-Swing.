import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonActionExample {
    public static void main (String[] args){
        // create a new frame
        JFrame frame = new JFrame("Simple Button");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel to hold the button
        JPanel panel = new JPanel();
        frame.add(panel);

        // Create a button
        JButton button = new JButton("Click Me");
        panel.add(button);

        // Add ActionListener to the button
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Display a message dialog when the button is clicked
                JOptionPane.showMessageDialog(frame, "button was clicked");
            }
        });
        // Set the frame visibility to true
        frame.setVisible(true);
    }
}
