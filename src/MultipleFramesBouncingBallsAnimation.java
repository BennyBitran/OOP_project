import biuoop.DrawSurface;
import biuoop.GUI;

import java.awt.Color;
import java.util.Random;

import static java.lang.Math.max;
import static java.lang.Math.min;

/**
 * @author Benny Bitran <Bennybitran@gmail.com>
 * Demonstrates functionality of ball and velocity classes on a GUI with multiple frames for balls to bounce off
 * @version 1.0
 * @since 2024-12-28
 */
public class MultipleFramesBouncingBallsAnimation {
    //fixed parameters along the whole class
    public static final int FRAME_SIZE_X = 800;
    public static final int FRAME_SIZE_Y = 600;
    public static final int[] EXTERNAL_FRAME = {0, 800, 0, 600};
    public static final int[] GRAY_FRAME = {50, 500, 50, 500};
    public static final int[] YELLOW_FRAME = {450, 600, 450, 600};

    /**
     * converts integer into color
     *
     * @param n number
     * @return color
     */
    public static Color selectColor(int n) {
        switch (n) {
            case 0:
                return Color.BLACK;
            case 1:
                return Color.BLUE;
            case 2:
                return Color.YELLOW;
            case 3:
                return Color.RED;
            case 4:
                return Color.ORANGE;
            case 5:
                return Color.GREEN;
            case 6:
                return Color.PINK;
            default:
                return Color.DARK_GRAY;
        }
    }

    /**
     * function creates a GUI with inner boxes and draws bouncing balls inside it
     *
     * <p>
     * creates fixed size GUI
     * creates new sleeper -- makes the animation have a fixed frame delay of 50ms
     * splits array of ball sizes into two arrays of balls:
     * - first half will be in the inner frame (gray), set random location and velocity direction inside inner box
     * - second half will be set outside gray frame and will bounce off it and off the yellow box
     * big balls = slow, small balls = fast
     * while loop runs animation of the moving and bouncing balls
     * for each set of balls its own bouncing rules
     * </p>
     *
     * @param ballSizes array of integers representing sizes of the balls.
     */
    static private void drawAnimation(int[] ballSizes) {
        GUI gui = new GUI("title", FRAME_SIZE_X, FRAME_SIZE_Y);
        biuoop.Sleeper sleeper = new biuoop.Sleeper();
        Random rand = new Random();
        //split array into two subgroups
        int mid = ballSizes.length / 2;
        //first group is the inner gray box group
        Ball[] internalBalls = new Ball[mid];
        int rangeX;
        int rangeY;
        for (int i = 0; i < mid; i++) {
            //set random starting position inside the inner box and random color
            rangeX = rand.nextInt(450 - 2 * ballSizes[i]) + ballSizes[i] + 51;
            rangeY = rand.nextInt(450 - 2 * ballSizes[i]) + ballSizes[i] + 51;
            internalBalls[i] = new Ball(rangeX, rangeY, ballSizes[i], selectColor(rand.nextInt(7)));

            //set slow speed for big balls and fast speed for little balls, both random direction
            int speed = max(5, min(200 / ballSizes[i], 50));

            internalBalls[i].setVelocity(Velocity.fromAngleAndSpeed(rand.nextInt(360), speed));
        }
        //second group is outside the gray box
        Ball[] externalBalls = new Ball[ballSizes.length - mid];
        for (int i = mid; i < ballSizes.length; i++) {
            //set random location right to the gray box
            rangeX = rand.nextInt(FRAME_SIZE_X - GRAY_FRAME[1] - (2 * ballSizes[i]))
                    + GRAY_FRAME[1] + ballSizes[i] + 1;

            rangeY = rand.nextInt(FRAME_SIZE_Y - YELLOW_FRAME[0] - (2 * ballSizes[i]))
                    + ballSizes[i] + 1;
            //set random color
            externalBalls[ballSizes.length - i - 1] = new Ball(rangeX, rangeY, ballSizes[i],
                    selectColor(rand.nextInt(7)));

            //set slow speed for big balls and fast speed for little balls, both random direction
            int speed = max(5, min(200 / ballSizes[i], 50));
            externalBalls[ballSizes.length - i - 1].setVelocity(Velocity.fromAngleAndSpeed(rand.nextInt(360), speed));
        }
        //array of arrays to represent all boxes. possible to add more :)
        int[][] boxes = {GRAY_FRAME, YELLOW_FRAME};
        //start animation
        while (true) {
            //need to draw everything each frame from the top
            DrawSurface d = gui.getDrawSurface();
            d.setColor(Color.GRAY);
            d.fillRectangle(50, 50, 450, 450);
            //change ball's direction when it is on the edge
            for (Ball ball : internalBalls) {
                //consider only gray frame as outer frame
                ball.moveOneStep(GRAY_FRAME);
                ball.drawOn(d);
            }
            for (Ball ball : externalBalls) {
                //consider GUI frame as outer frame and all boxes in the boxes array
                ball.moveOneStepWithRectangles(EXTERNAL_FRAME, boxes);
                ball.drawOn(d);
            }
            //in order to cover internal balls, draw yellow box last
            d.setColor(Color.YELLOW);
            d.fillRectangle(450, 450, 150, 150);
            gui.show(d);
            sleeper.sleepFor(50); // wait for 50 milliseconds.
        }

    }

    /**
     * Main function parse command line arguments into integers representing ball sizes and runs drawAnimation
     *
     * @param args command line arguments representing ball sizes
     */
    public static void main(String[] args) {
        int[] ballSizes = new int[args.length];
        for (int i = 0; i < ballSizes.length; i++) {
            ballSizes[i] = Integer.parseInt(args[i]);
        }
        drawAnimation(new int[]{10, 15, 10, 20});

    }
}
