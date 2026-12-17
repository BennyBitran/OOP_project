import biuoop.DrawSurface;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Level 3: Classic stepped 5-row pyramid over a nocturnal city tower silhouette.
 */
public class Green3Level implements LevelInformation {
    @Override
    public int numberOfBalls() {
        return 2;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        return Arrays.asList(
                Velocity.fromAngleAndSpeed(-30, 5.5),
                Velocity.fromAngleAndSpeed(30, 5.5)
        );
    }

    @Override
    public int paddleSpeed() {
        return 8;
    }

    @Override
    public int paddleWidth() {
        return 100;
    }

    @Override
    public String levelName() {
        return "Green 3";
    }

    @Override
    public Sprite getBackground() {
        return new Sprite() {
            @Override
            public void drawOn(DrawSurface d) {
                d.setColor(new Color(18, 92, 34));
                d.fillRectangle(0, 20, 800, 580);

                // Tower antenna and beacon
                d.setColor(new Color(70, 74, 82));
                d.fillRectangle(110, 205, 10, 195);
                d.setColor(new Color(55, 58, 66));
                d.fillRectangle(98, 400, 34, 45);
                d.setColor(new Color(38, 40, 46));
                d.fillRectangle(65, 445, 100, 155);

                // Lit windows
                d.setColor(Color.WHITE);
                for (int row = 0; row < 5; row++) {
                    for (int col = 0; col < 5; col++) {
                        d.fillRectangle(75 + col * 18, 456 + row * 28, 10, 18);
                    }
                }

                // Glowing beacon tip
                d.setColor(new Color(235, 155, 70));
                d.fillCircle(115, 200, 12);
                d.setColor(new Color(225, 55, 45));
                d.fillCircle(115, 200, 7);
                d.setColor(Color.WHITE);
                d.fillCircle(115, 200, 3);
            }

            @Override
            public void timePassed() {
            }
        };
    }

    @Override
    public List<Block> blocks() {
        List<Block> blocks = new ArrayList<>();
        int[] counts = {10, 9, 8, 7, 6};
        Color[] colors = {
                Color.GRAY,
                Color.RED,
                Color.YELLOW,
                Color.BLUE,
                Color.WHITE
        };
        int bw = 50;
        int bh = 22;
        int startY = 140;
        for (int r = 0; r < counts.length; r++) {
            int n = counts[r];
            int startX = 780 - n * bw;
            int y = startY + r * bh;
            for (int c = 0; c < n; c++) {
                blocks.add(new Block(new Rectangle(new Point(startX + c * bw, y), bw, bh), colors[r]));
            }
        }
        return blocks;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return 40;
    }
}
