import java.awt.*;

public class FlappyBird {
    private int x = GameConstants.BOARD_WIDTH / 8;
    private int y = GameConstants.BOARD_HEIGHT / 2;
    private Image image;
    private int velocity = -9;

    public FlappyBird(Image image) {
        this.image = image;
    }

    public static int getWidth() {
        return 34;
    }

    public static int getHeight() {
        return 24;
    }

    public Image getImage() {
        return image;
    }

    public int getVelocity() {
        return velocity;
    }

    public void setVelocity(int velocity) {
        this.velocity = velocity;
    }

    public int getGravity() {
        return 1;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
