import biuoop.DrawSurface;
import java.awt.Color;

/**
 * Top-right HUD sprite rendering the active level title.
 */
public class LevelNameIndicator implements Sprite {
    private final String levelName;

    public LevelNameIndicator(String levelName) {
        this.levelName = levelName;
    }

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawText(540, 15, "Level Name: " + this.levelName, 14);
    }

    @Override
    public void timePassed() {
    }
}
