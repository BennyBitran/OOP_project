import biuoop.DrawSurface;
import java.awt.Color;

/**
 * Pause overlay displayed until the user presses the stop key.
 */
public class PauseScreen implements Animation {
    @Override
    public void doOneFrame(DrawSurface d) {
        d.setColor(new Color(22, 28, 42));
        d.fillRectangle(0, 0, d.getWidth(), d.getHeight());
        d.setColor(new Color(255, 210, 80));
        d.drawText(265, 260, "PAUSED", 56);
        d.setColor(Color.WHITE);
        d.drawText(235, 330, "Press SPACE to resume", 26);
    }

    @Override
    public boolean shouldStop() {
        return false;
    }
}
