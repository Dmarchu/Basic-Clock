import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        try {
            new Relohito(200,100);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    private static class Relohito extends JFrame {
        public Relohito(int width, int height) throws IOException {
            JLabel hour = new JLabel(LocalTime.now().toString().substring(0,8));
            hour.setFont(new Font("Verdana", Font.BOLD, 35));
            hour.setBackground(new Color(50,50,50)); hour.setForeground(new Color(255,255,255));

            javax.swing.Timer tiempo = new javax.swing.Timer(1000, e -> hour.setText(LocalTime.now().toString().substring(0,8)));
            tiempo.setRepeats(true); tiempo.start();

            JPanel mainPanel = new JPanel(); mainPanel.setBackground(new Color(50,50,50));
            mainPanel.setBounds(0,0, width, height); mainPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1, true));
            mainPanel.add(hour);

            this.add(mainPanel); this.setIconImage(ImageIO.read(Main.class.getResource("clock.png")).getScaledInstance(200,200,Image.SCALE_SMOOTH));
            this.setSize(width, height); this.setLocationRelativeTo(null); this.setLocation(getX(),-35);
            this.setVisible(true); this.setDefaultCloseOperation(EXIT_ON_CLOSE); this.setAlwaysOnTop(true);
        }
    }
}

