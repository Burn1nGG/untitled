import javax.swing.*;
import java.awt.*;

public class Banner extends JPanel implements Runnable {

    String msg = " Java rules the Web ";
    Thread t;
    boolean stopFlag;

    public Banner() {
        t = new Thread(this);
        stopFlag = false;
        t.start();
        //int i=0;
    }

    public void run() {
        while (!stopFlag) {
            try {
                repaint();
                Thread.sleep(250);
            } catch (InterruptedException e) {}
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g); //git

        char ch = msg.charAt(0);
        msg = msg.substring(1) + ch;
        g.drawString(msg, 50, 30);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Banner");
        Banner banner = new Banner();
//empty line?
        frame.add(banner);
        frame.setSize(300, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
