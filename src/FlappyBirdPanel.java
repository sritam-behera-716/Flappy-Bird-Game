import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Iterator;

public class FlappyBirdPanel extends JPanel implements ActionListener, KeyListener {
    private final Image backgroundImage;
    private final Image topPipeImage;
    private final Image bottomPipeImage;

    private final FlappyBird flappyBird;
    private final ArrayList<Pipe> pipes;

    private final Timer gameLoopTimer;
    private final Timer placePipeTimer;

    private boolean gameOver;
    private double score;

    FlappyBirdPanel() {
        this.setPreferredSize(new Dimension(GameConstants.BOARD_WIDTH, GameConstants.BOARD_HEIGHT));
        this.setFocusable(true);
        addKeyListener(this);

        backgroundImage = new ImageIcon("assets/flappybirdbackground.png").getImage();
//        backgroundImage = new ImageIcon("assets/bg.png").getImage();
        Image birdImage = new ImageIcon("assets/flappybird.png").getImage();
        topPipeImage = new ImageIcon("assets/toppipe.png").getImage();
        bottomPipeImage = new ImageIcon("assets/bottompipe.png").getImage();

        flappyBird = new FlappyBird(birdImage);
        pipes = new ArrayList<>();
        gameOver = false;
        score = 0.0;

        placePipeTimer = new Timer(1500, this);
        placePipeTimer.start();

        gameLoopTimer = new Timer(GameConstants.getFrame(), this);
        gameLoopTimer.start();
    }

    private void placePipes() {
        int randomPipeY = (int) (-(Pipe.getHeight() / 4) - Math.random() * (Pipe.getHeight() / 2));
        int openingSpace = GameConstants.BOARD_HEIGHT / 4;

        Pipe topPipe = new Pipe(topPipeImage);
        topPipe.setY(randomPipeY);
        pipes.add(topPipe);

        Pipe bottomPipe = new Pipe(bottomPipeImage);
        bottomPipe.setY(topPipe.getY() + Pipe.getHeight() + openingSpace);
        pipes.add(bottomPipe);
    }

    private void move() {
        flappyBird.setVelocity(flappyBird.getVelocity() + flappyBird.getGravity());
        flappyBird.setY(Math.max(flappyBird.getY() + flappyBird.getVelocity(), 0));

        Iterator<Pipe> iterator = pipes.iterator();

        while (iterator.hasNext()){
            Pipe pipe = iterator.next();
            pipe.setX(pipe.getX() + pipe.getVelocity());

            if (!pipe.isPassed() && flappyBird.getX() > pipe.getX() + Pipe.getWidth()) {
                score = score + 0.5;
                pipe.setPassed(true);
                Sound.playSound("point.wav");
            }

            if (collision(flappyBird, pipe)) {
                Sound.playSound("hit.wav");
                gameOver = true;
            }

            if (pipe.getX() + Pipe.getWidth() < 0) {
                iterator.remove();
            }
        }

        if (flappyBird.getY() > GameConstants.BOARD_HEIGHT) {
            gameOver = true;
            Sound.playSound("die.wav");
        }
    }

    private boolean collision(FlappyBird flappyBird, Pipe pipe) {
        return flappyBird.getX() < pipe.getX() + Pipe.getWidth() && flappyBird.getX() + FlappyBird.getWidth() > pipe.getX() && flappyBird.getY() < pipe.getY() + Pipe.getHeight() && flappyBird.getY() + FlappyBird.getHeight() > pipe.getY();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, GameConstants.BOARD_WIDTH, GameConstants.BOARD_HEIGHT, null);
        g.drawImage(flappyBird.getImage(), flappyBird.getX(), flappyBird.getY(), FlappyBird.getWidth(), FlappyBird.getHeight(), null);

        for (Pipe pipe : pipes) {
            g.drawImage(pipe.getImage(), pipe.getX(), pipe.getY(), Pipe.getWidth(), Pipe.getHeight(), null);
        }

        g.setFont(new Font("Ariel", Font.PLAIN, 32));
        if (gameOver) {
            g.drawString("Game Over : " + (int) score, 10, 35);
        } else {
            g.drawString(String.valueOf((int) score), 10, 35);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == gameLoopTimer) {
            move();
            repaint();

            if (gameOver) {
                placePipeTimer.stop();
                gameLoopTimer.stop();
            }
        } else {
            placePipes();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            flappyBird.setVelocity(-9);
            Sound.playSound("flap.wav");

            if (gameOver) {
                flappyBird.setY(GameConstants.BOARD_HEIGHT / 2);
                flappyBird.setVelocity(flappyBird.getVelocity());
                pipes.clear();
                gameOver = false;
                score = 0.0;
                placePipeTimer.start();
                gameLoopTimer.start();
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}