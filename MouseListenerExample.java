import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MouseListenerExample {
    public static void main (String[] args){
        // create a new frame
        JFrame frame = new JFrame("Simple MouseListener Example");
        frame.setSize(300,200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // create a Label
        JLabel label = new JLabel("Hover Over me!", SwingConstants.CENTER);
        frame.add(label);

        // create MouseListener to the Label;
        label.addMouseListener (new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e){
            }
            @Override
            public void mousePressed(MouseEvent e){
                label.setText("Muse Pressed");
            }
            @Override
            public void mouseReleased(MouseEvent e){
                label.setText("Mouse Released");
            }
            public void mouseEntered(MouseEvent e){
                label.setText("Mouse Entered");
            }
            @Override
            public void mouseExited(MouseEvent e){
                label.setText("Hover over me!");
            }
        });
        // set the frame visibility to true
        frame.setVisible(true);
    }
}