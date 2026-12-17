import biuoop.DrawSurface;
import java.awt.Color;

/**
 * End-of-game summary screen showing win/loss status and final score.
 */
public class EndScreen implements Animation {
    private final boolean win;
    private final int finalScore;

    public EndScreen(boolean win, int finalScore) {
        this.win = win;
        this.finalScore = finalScore;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        d.setColor(this.win ? new Color(16, 48, 36) : new Color(50, 18, 24));
        d.fillRectangle(0, 0, d.getWidth(), d.getHeight());

        d.setColor(this.win ? new Color(110, 235, 160) : new Color(255, 120, 120));
        String title = this.win ? "You Win!" : "Game Over";
        d.drawText(250, 240, title, 56);

        d.setColor(Color.WHITE);
        d.drawText(255, 315, "Your score is " + this.finalScore, 32);
        d.setColor(new Color(210, 215, 225));
        d.drawText(265, 385, "Press SPACE to exit", 22);
    }

    @Override
    public boolean shouldStop() {
        return false;
    }
}
