import javax.swing.*;

public class CheckBoxRadioButtonExample {
    public static void main (String[] args){
        JFrame frame = new JFrame("Check Box Radio Example");
        JCheckBox checkBox = new JCheckBox("Check me!");
        checkBox.setBounds(50, 50, 100, 30);

        JRadioButton radioButton = new JRadioButton("Select me");
        radioButton.setBounds(50, 100, 100, 30);

        frame.add(checkBox);
        frame.add(radioButton);
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.setVisible(true);

    }
}
