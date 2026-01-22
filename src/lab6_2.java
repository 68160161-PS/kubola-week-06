import javax.swing.*;
import java.awt.*;

public class lab6_2 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Show picture on Label");
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon ima = new ImageIcon("C:\\Users\\NITRO 165Hz\\Downloads\\งาน (ภาพ)\\e424faabb572f6173b87b579e377e23a.jpg");

        Image img = ima.getImage().getScaledInstance(250, 280, Image.SCALE_SMOOTH);

        JLabel label = new JLabel(new ImageIcon(img));
        label.setHorizontalAlignment(JLabel.CENTER);

        frame.add(label);
        frame.setVisible(true);
    }
}
