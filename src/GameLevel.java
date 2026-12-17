import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import java.awt.Color;
import java.util.List;

/**
 * Playable single level implementing {@link Animation}, managing sprites, collidables,
 * ball spawning, block removal, pause handling, and level-clear bonus scoring.
 */
public class GameLevel implements Animation {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BORDER = 20;
    private static final int HUD_HEIGHT = 20;

    private final LevelInformation levelInfo;
    private final AnimationRunner runner;
    private final KeyboardSensor keyboard;
    private final Counter score;
    private final Counter lives;
    private final Counter remainingBlocks;
    private final Counter remainingBalls = new Counter();
    private final SpriteCollection sprites = new SpriteCollection();
    private final GameEnvironment environment = new GameEnvironment();
    private Paddle paddle;
    private boolean running = false;

    public GameLevel(
            LevelInformation levelInfo,
            KeyboardSensor keyboard,
            AnimationRunner runner,
            Counter score,
            Counter lives) {
        this.levelInfo = levelInfo;
        this.keyboard = keyboard;
        this.runner = runner;
        this.score = score;
        this.lives = lives;
        this.remainingBlocks = new Counter(levelInfo.numberOfBlocksToRemove());
    }

    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }

    public void removeCollidable(Collidable c) {
        this.environment.removeCollidable(c);
    }

    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }

    public void removeSprite(Sprite s) {
        this.sprites.removeSprite(s);
    }

    public int getRemainingBlocksCount() {
        return this.remainingBlocks.getValue();
    }

    /**
     * Initialize background, borders, death-region listener, blocks, and HUD sprites.
     */
    public void initialize() {
        this.addSprite(this.levelInfo.getBackground());

        // Borders (top sits below the 20px HUD bar)
        Block top = new Block(new Rectangle(new Point(0, HUD_HEIGHT), WIDTH, BORDER), Color.GRAY);
        Block left = new Block(new Rectangle(new Point(0, HUD_HEIGHT), BORDER, HEIGHT - HUD_HEIGHT), Color.GRAY);
        Block right = new Block(new Rectangle(new Point(WIDTH - BORDER, HUD_HEIGHT), BORDER, HEIGHT - HUD_HEIGHT), Color.GRAY);
        top.addToGame(this);
        left.addToGame(this);
        right.addToGame(this);

        // Off-screen death region at the bottom edge
        Block deathRegion = new Block(new Rectangle(new Point(0, HEIGHT + 2), WIDTH, BORDER), Color.GRAY);
        deathRegion.addHitListener(new BallRemover(this, this.remainingBalls));
        this.addCollidable(deathRegion);

        // Level blocks
        BlockRemover blockRemover = new BlockRemover(this, this.remainingBlocks);
        ScoreTrackingListener scoreListener = new ScoreTrackingListener(this.score);
        for (Block block : this.levelInfo.blocks()) {
            block.addHitListener(blockRemover);
            block.addHitListener(scoreListener);
            block.addToGame(this);
        }

        // HUD indicators
        this.addSprite(new ScoreIndicator(this.score));
        this.addSprite(new LivesIndicator(this.lives));
        this.addSprite(new LevelNameIndicator(this.levelInfo.levelName()));
    }

    /**
     * Run a single life attempt: spawn balls & centered paddle, count down, and execute frame loop.
     */
    public void playOneTurn() {
        this.createBallsAndPaddle();
        this.runner.run(new CountdownAnimation(2.0, 3, this.sprites));
        this.running = true;
        this.runner.run(this);
        if (this.paddle != null) {
            this.paddle.removeFromGame(this);
            this.paddle = null;
        }
    }

    /**
     * Run turns until the level is cleared or player lives reach zero.
     */
    public void run() {
        while (this.remainingBlocks.getValue() > 0 && this.lives.getValue() > 0) {
            this.playOneTurn();
            if (this.remainingBlocks.getValue() > 0) {
                this.lives.decrease(1);
            }
        }
    }

    private void createBallsAndPaddle() {
        int pw = this.levelInfo.paddleWidth();
        this.paddle = new Paddle(
                new Rectangle(new Point((WIDTH - pw) / 2.0, HEIGHT - 36), pw, 16),
                new Color(245, 165, 35),
                BORDER,
                WIDTH - BORDER,
                this.levelInfo.paddleSpeed()
        );
        this.paddle.setKeyboard(this.keyboard);
        this.paddle.addToGame(this);

        List<Velocity> velocities = this.levelInfo.initialBallVelocities();
        for (Velocity v : velocities) {
            Ball ball = new Ball(new Point(WIDTH / 2.0, HEIGHT - 50), 6, Color.WHITE);
            ball.setVelocity(v);
            ball.setGameEnvironment(this.environment);
            ball.addToGame(this);
            this.remainingBalls.increase(1);
        }
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        this.sprites.drawAllOn(d);
        this.sprites.notifyAllTimePassed();

        if (this.keyboard.isPressed("p") || this.keyboard.isPressed("P")) {
            this.runner.run(new KeyPressStoppableAnimation(
                    this.keyboard, KeyboardSensor.SPACE_KEY, new PauseScreen()
            ));
        }

        if (this.remainingBlocks.getValue() <= 0) {
            this.score.increase(100);
            this.running = false;
        } else if (this.remainingBalls.getValue() <= 0) {
            this.running = false;
        }
    }

    @Override
    public boolean shouldStop() {
        return !this.running;
    }
}
