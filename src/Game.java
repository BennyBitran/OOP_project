import biuoop.GUI;
import biuoop.DrawSurface;
import biuoop.Sleeper;

import java.awt.Color;

public class Game {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int FPS = 60;
    private static final int BORDER = 20;

    private final SpriteCollection sprites = new SpriteCollection();
    private final GameEnvironment environment = new GameEnvironment();
    private GUI gui;
    private Sleeper sleeper;

    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }

    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }

    public void initialize() {
        this.gui = new GUI("Arkanoid", WIDTH, HEIGHT);
        this.sleeper = new Sleeper();

        // --- borders (keep bottom so balls never leave) ---
        Block top = new Block(new Rectangle(new Point(0, 20), WIDTH, BORDER), Color.GRAY);
        Block left = new Block(new Rectangle(new Point(0, 20), BORDER, HEIGHT - 20), Color.GRAY);
        Block right = new Block(new Rectangle(new Point(WIDTH - BORDER, 20), BORDER, HEIGHT - 20), Color.GRAY);
        Block bottom = new Block(new Rectangle(new Point(0, HEIGHT - BORDER), WIDTH, BORDER), Color.GRAY);
        top.addToGame(this);
        left.addToGame(this);
        right.addToGame(this);
        bottom.addToGame(this);

        // --- paddle (wrap-around behavior is in your Paddle.moveLeft/Right) ---
        Paddle paddle = new Paddle(
                new Rectangle(new Point((WIDTH - 120) / 2.0, HEIGHT - 40), 120, 15),
                Color.ORANGE, BORDER, WIDTH - BORDER, 8
        );
        paddle.setKeyboard(this.gui.getKeyboardSensor());
        paddle.addToGame(this);

        // --- blocks pyramid (centered rows, each row a different color) ---
        int bw = 50, bh = 20;               // block width/height
        int startY = 80;                    // first row Y
        int gapY = 2;                       // small vertical gap
        // counts per row, top->bottom (top gray, then colored rows)
        int[] counts = {12, 11, 10, 9, 8, 7};
        Color[] colors = {Color.GRAY, Color.RED, Color.YELLOW, Color.BLUE, new Color(255, 140, 0), Color.GREEN};

        int y = startY;
        for (int r = 0; r < counts.length; r++) {
            int n = counts[r];
            int rowWidth = n * bw;
            int startX = (WIDTH - rowWidth) / 2;  // center the row
            for (int i = 0; i < n; i++) {
                Block b = new Block(
                        new Rectangle(new Point(startX + i * bw, y), bw, bh),
                        colors[r]
                );
                b.addToGame(this);
            }
            y += bh + gapY;
        }

        // --- two balls (different angles) ---
        Ball b1 = new Ball(new Point(350, 450), 7, Color.WHITE);
        b1.setVelocity(Velocity.fromAngleAndSpeed(330, 5.0)); // up-right
        b1.setGameEnvironment(this.environment);
        b1.addToGame(this);

        Ball b2 = new Ball(new Point(420, 550), 7, Color.WHITE);
        b2.setVelocity(Velocity.fromAngleAndSpeed(0, 5.0)); // up-left
        b2.setGameEnvironment(this.environment);
        b2.addToGame(this);
    }

    public void run() {
        int msPerFrame = 1000 / FPS;
        while (true) {
            long start = System.currentTimeMillis();

            DrawSurface d = this.gui.getDrawSurface();
            //paint blue background
            d.setColor(Color.BLUE);
            d.fillRectangle(0, 0, WIDTH, HEIGHT);

            this.sprites.drawAllOn(d);
            this.gui.show(d);
            this.sprites.notifyAllTimePassed();

            long used = System.currentTimeMillis() - start;
            long left = msPerFrame - used;
            if (left > 0) this.sleeper.sleepFor(left);
        }
    }

    public void addBall(Ball b) {
        b.setGameEnvironment(this.environment);
        b.addToGame(this);
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.initialize();
        game.run();
    }
}
