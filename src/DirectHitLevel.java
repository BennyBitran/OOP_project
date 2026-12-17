import biuoop.DrawSurface;
import java.awt.Color;
import java.util.Collections;
import java.util.List;

/**
 * Level 1: Single target block in a precision crosshair arena.
 */
public class DirectHitLevel implements LevelInformation {
    @Override
    public int numberOfBalls() {
        return 1;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        return Collections.singletonList(Velocity.fromAngleAndSpeed(0, 5.5));
    }

    @Override
    public int paddleSpeed() {
        return 8;
    }

    @Override
    public int paddleWidth() {
        return 110;
    }

    @Override
    public String levelName() {
        return "Direct Hit";
    }

    @Override
    public Sprite getBackground() {
        return new Sprite() {
            @Override
            public void drawOn(DrawSurface d) {
                d.setColor(Color.BLACK);
                d.fillRectangle(0, 20, 800, 580);
                int cx = 400;
                int cy = 175;
                d.setColor(new Color(40, 95, 220));
                d.drawCircle(cx, cy, 60);
                d.drawCircle(cx, cy, 95);
                d.drawCircle(cx, cy, 130);
                d.drawLine(cx, 35, cx, cy - 25);
                d.drawLine(cx, cy + 25, cx, 320);
                d.drawLine(250, cy, cx - 25, cy);
                d.drawLine(cx + 25, cy, 550, cy);
            }

            @Override
            public void timePassed() {
            }
        };
    }

    @Override
    public List<Block> blocks() {
        return Collections.singletonList(
                new Block(new Rectangle(new Point(385, 160), 30, 30), Color.RED)
        );
    }

    @Override
    public int numberOfBlocksToRemove() {
        return 1;
    }
}
