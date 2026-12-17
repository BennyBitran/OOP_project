import biuoop.DrawSurface;
import java.awt.Color;

/**
 * Displays a 3-2-1 countdown overlaid on the frozen game screen before play begins.
 */
public class CountdownAnimation implements Animation {
    private final double numOfSeconds;
    private final int countFrom;
    private final SpriteCollection gameScreen;
    private final long startMillis;
    private boolean stop = false;

    public CountdownAnimation(double numOfSeconds, int countFrom, SpriteCollection gameScreen) {
        this.numOfSeconds = numOfSeconds;
        this.countFrom = countFrom;
        this.gameScreen = gameScreen;
        this.startMillis = System.currentTimeMillis();
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        this.gameScreen.drawAllOn(d);

        long elapsed = System.currentTimeMillis() - this.startMillis;
        double millisPerStep = (this.numOfSeconds * 1000.0) / this.countFrom;
        int currentNumber = this.countFrom - (int) (elapsed / millisPerStep);

        if (currentNumber <= 0) {
            this.stop = true;
            return;
        }

        String text = String.valueOf(currentNumber);
        d.setColor(new Color(0, 0, 0));
        d.drawText(384, 334, text, 64);
        d.setColor(new Color(255, 220, 60));
        d.drawText(380, 330, text, 64);
    }

    @Override
    public boolean shouldStop() {
        return this.stop;
    }
}
