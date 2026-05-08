import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyListenerExample {
    public static void main(String [] args){
        JFrame frame = new JFrame("Simple Listener Example");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        frame.add(panel);
        JLabel label = new JLabel("Press any Key ");
        panel.add(label);
        JTextField textField = new JTextField(20);
        panel.add(textField);

        // Add KeyListener to the text field
        textField.addKeyListener(new KeyAdapter() {
           @Override
           public void keyTyped(KeyEvent e){
               label.setText("Key Typed: " + e.getKeyChar());
           }
           @Override
            public void keyPressed(KeyEvent e ){
           }
           @Override
            public void keyReleased(KeyEvent e){
           }
        });
        frame.setVisible(true);
    }
}
