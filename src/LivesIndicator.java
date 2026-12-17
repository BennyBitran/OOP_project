import biuoop.DrawSurface;
import java.awt.Color;

/**
 * Top-left HUD sprite rendering remaining player lives.
 */
public class LivesIndicator implements Sprite {
    private final Counter lives;

    public LivesIndicator(Counter lives) {
        this.lives = lives;
    }

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawText(40, 15, "Lives: " + this.lives.getValue(), 14);
    }

    @Override
    public void timePassed() {
    }
}
