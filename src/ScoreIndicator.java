import biuoop.DrawSurface;
import java.awt.Color;

/**
 * Top HUD bar sprite rendering the current player score.
 */
public class ScoreIndicator implements Sprite {
    private final Counter score;

    public ScoreIndicator(Counter score) {
        this.score = score;
    }

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(new Color(240, 240, 240));
        d.fillRectangle(0, 0, 800, 20);
        d.setColor(Color.BLACK);
        d.drawRectangle(0, 0, 800, 20);
        d.drawText(360, 15, "Score: " + this.score.getValue(), 14);
    }

    @Override
    public void timePassed() {
    }
}
