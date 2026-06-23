import java.awt.*;
import javax.swing.*;

/**
 * Animated banner component that scrolls text across the panel.
 */
public class Banner extends JPanel {

    private static final long serialVersionUID = 1L;
    private static final int SLEEP_TIME = 250;
    private static final int TEXT_X = 50;
    private static final int TEXT_Y = 30;

    private String msg = " Java rules the Web ";
    private Thread animationThread;
    private volatile boolean running;

    public Banner() {
        setPreferredSize(new Dimension(300, 100));
        setBackground(Color.WHITE);
        setForeground(Color.BLACK);
        startAnimation();
    }

    private void startAnimation() {
        running = true;
        animationThread = new Thread(this::animate);
        animationThread.setName("BannerAnimator");
        animationThread.setDaemon(false);
        animationThread.start();
    }

    private void animate() {
        while (running) {
            try {
                repaint();
                Thread.sleep(SLEEP_TIME);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (g instanceof Graphics2D) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        }
        synchronized (this) {
            if (msg.length() > 0) {
                char ch = msg.charAt(0);
                msg = msg.substring(1) + ch;
            }
        }
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString(msg, TEXT_X, TEXT_Y);
    }

    public void stop() {
        running = false;
        if (animationThread != null) {
            try {
                animationThread.join(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
