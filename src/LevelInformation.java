import java.util.List;

/**
 * Blueprint defining geometry, velocities, paddle specs, and visuals for a game level.
 */
public interface LevelInformation {
    int numberOfBalls();

    List<Velocity> initialBallVelocities();

    int paddleSpeed();

    int paddleWidth();

    String levelName();

    Sprite getBackground();

    List<Block> blocks();

    int numberOfBlocksToRemove();
}
