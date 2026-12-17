import biuoop.DrawSurface;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Level 4: Full 7-row wall (105 blocks) with three balls under a raincloud sky.
 */
public class FinalFourLevel implements LevelInformation {
    @Override
    public int numberOfBalls() {
        return 3;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        return Arrays.asList(
                Velocity.fromAngleAndSpeed(-35, 5.5),
                Velocity.fromAngleAndSpeed(0, 5.5),
                Velocity.fromAngleAndSpeed(35, 5.5)
        );
    }

    @Override
    public int paddleSpeed() {
        return 9;
    }

    @Override
    public int paddleWidth() {
        return 100;
    }

    @Override
    public String levelName() {
        return "Final Four";
    }

    @Override
    public Sprite getBackground() {
        return new Sprite() {
            @Override
            public void drawOn(DrawSurface d) {
                d.setColor(new Color(32, 138, 212));
                d.fillRectangle(0, 20, 800, 580);

                drawRainCloud(d, 110, 390);
                drawRainCloud(d, 595, 485);
            }

            private void drawRainCloud(DrawSurface d, int x, int y) {
                d.setColor(new Color(220, 232, 245));
                for (int i = 0; i < 10; i++) {
                    d.drawLine(x + i * 10, y + 10, x - 25 + i * 10, 600);
                }
                d.setColor(new Color(210, 214, 220));
                d.fillCircle(x, y, 24);
                d.fillCircle(x + 22, y + 12, 26);
                d.setColor(new Color(192, 198, 206));
                d.fillCircle(x + 42, y - 6, 28);
                d.setColor(new Color(175, 182, 190));
                d.fillCircle(x + 62, y + 12, 22);
                d.fillCircle(x + 80, y + 2, 26);
            }

            @Override
            public void timePassed() {
            }
        };
    }

    @Override
    public List<Block> blocks() {
        List<Block> blocks = new ArrayList<>();
        Color[] rowColors = {
                Color.GRAY,
                Color.RED,
                Color.YELLOW,
                Color.GREEN,
                Color.WHITE,
                Color.PINK,
                Color.CYAN
        };
        double bw = 760.0 / 15.0;
        double bh = 22.0;
        double startY = 100.0;
        for (int r = 0; r < rowColors.length; r++) {
            double y = startY + r * bh;
            for (int c = 0; c < 15; c++) {
                double x = 20.0 + c * bw;
                blocks.add(new Block(new Rectangle(new Point(x, y), bw, bh), rowColors[r]));
            }
        }
        return blocks;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return 105;
    }
}
