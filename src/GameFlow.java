import biuoop.KeyboardSensor;
import java.util.List;

/**
 * Orchestrates progression across a sequence of {@link LevelInformation} stages.
 */
public class GameFlow {
    private final AnimationRunner animationRunner;
    private final KeyboardSensor keyboardSensor;
    private final Counter score = new Counter(0);
    private final Counter lives;

    public GameFlow(AnimationRunner animationRunner, KeyboardSensor keyboardSensor, int initialLives) {
        this.animationRunner = animationRunner;
        this.keyboardSensor = keyboardSensor;
        this.lives = new Counter(initialLives);
    }

    public void runLevels(List<LevelInformation> levels) {
        boolean won = true;
        for (LevelInformation levelInfo : levels) {
            GameLevel level = new GameLevel(
                    levelInfo,
                    this.keyboardSensor,
                    this.animationRunner,
                    this.score,
                    this.lives
            );
            level.initialize();
            level.run();

            if (this.lives.getValue() <= 0) {
                won = false;
                break;
            }
        }

        this.animationRunner.run(new KeyPressStoppableAnimation(
                this.keyboardSensor,
                KeyboardSensor.SPACE_KEY,
                new EndScreen(won, this.score.getValue())
        ));
    }
}
