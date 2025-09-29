import java.awt.*;

public class Pipe {
    private final Image image;
    private int x = GameConstants.BOARD_WIDTH;
    private int y = 0;
    private boolean passed = false;

    public Pipe(Image image) {
        this.image = image;
    }

    public static int getWidth() {
        return 64;
    }

    public static int getHeight() {
        return 512;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isPassed() {
        return passed;
    }

    public void setPassed(boolean passed) {
        this.passed = passed;
    }

    public Image getImage() {
        return image;
    }

    public int getVelocity() {
        return -4;
    }
}