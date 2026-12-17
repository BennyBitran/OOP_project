import biuoop.DrawSurface;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Level 2: Ten-ball rainbow wave with an extra-wide paddle and sunburst backdrop.
 */
public class WideEasyLevel implements LevelInformation {
    @Override
    public int numberOfBalls() {
        return 10;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> velocities = new ArrayList<>();
        int[] angles = {-45, -36, -27, -18, -9, 9, 18, 27, 36, 45};
        for (int angle : angles) {
            velocities.add(Velocity.fromAngleAndSpeed(angle, 5.2));
        }
        return velocities;
    }

    @Override
    public int paddleSpeed() {
        return 7;
    }

    @Override
    public int paddleWidth() {
        return 580;
    }

    @Override
    public String levelName() {
        return "Wide Easy";
    }

    @Override
    public Sprite getBackground() {
        return new Sprite() {
            @Override
            public void drawOn(DrawSurface d) {
                d.setColor(Color.WHITE);
                d.fillRectangle(0, 20, 800, 580);
                int sunX = 150;
                int sunY = 140;
                d.setColor(new Color(245, 225, 145));
                for (int x = 20; x <= 780; x += 10) {
                    d.drawLine(sunX, sunY, x, 250);
                }
                d.setColor(new Color(245, 232, 168));
                d.fillCircle(sunX, sunY, 62);
                d.setColor(new Color(240, 210, 85));
                d.fillCircle(sunX, sunY, 48);
                d.setColor(new Color(252, 228, 45));
                d.fillCircle(sunX, sunY, 36);
            }

            @Override
            public void timePassed() {
            }
        };
    }

    @Override
    public List<Block> blocks() {
        List<Block> blocks = new ArrayList<>();
        Color[] palette = {
                Color.RED, Color.RED,
                Color.ORANGE, Color.ORANGE,
                Color.YELLOW, Color.YELLOW,
                Color.GREEN, Color.GREEN, Color.GREEN,
                Color.BLUE, Color.BLUE,
                Color.PINK, Color.PINK,
                Color.CYAN, Color.CYAN
        };
        double blockWidth = 760.0 / 15.0;
        for (int i = 0; i < 15; i++) {
            double x = 20 + i * blockWidth;
            blocks.add(new Block(new Rectangle(new Point(x, 250), blockWidth, 24), palette[i]));
        }
        return blocks;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return 15;
    }
}
