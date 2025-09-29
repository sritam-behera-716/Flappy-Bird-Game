import javax.swing.*;
import java.awt.*;

public class FlappyBirdFrame extends JFrame {
    public FlappyBirdFrame() {
        this.setTitle("Flappy Bird");
        this.setSize(GameConstants.BOARD_WIDTH, GameConstants.BOARD_HEIGHT);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Image icon = new ImageIcon("assets/flappybird.png").getImage();
        this.setIconImage(icon);

        FlappyBirdPanel flappyBird = new FlappyBirdPanel();
        this.add(flappyBird);
        this.pack();
        flappyBird.requestFocus();
        this.setVisible(true);
    }
}