// 208665000 Benny Bitran

import java.util.Random;
import java.awt.Color;

import biuoop.GUI;
import biuoop.DrawSurface;

/**
 * @author Benny Bitran <Bennybitran@gmail.com>
 * This class visually demonstrates functionality of ball and velocity classes on a GUI
 * @version 1.0
 * @since 2024-12-28
 */
public class MultipleBouncingBallsAnimation {
    public static final int FRAME_SIZE = 200;

    /**
     * function creates a GUI and draws bouncing balls inside it
     *
     * <p>
     *     creates fixed size GUI
     *     creates new sleeper -- makes the animation have a fixed frame delay of 50ms
     *     creates array of balls with their corresponding sizes
     *     sets their location randomly inside the GUI limits
     *     sets random direction for their movement and sets a higher speed to smaller balls (and vice versa)
     *     while loop runs animation of the moving and bouncing balls
     * </p>
     * @param ballSizes array of integers representing sizes of the balls.
     */
    static private void drawAnimation(int[] ballSizes) {
        GUI gui = new GUI("title", FRAME_SIZE, FRAME_SIZE);
        biuoop.Sleeper sleeper = new biuoop.Sleeper();
        Random rand = new Random();
        Ball[] balls = new Ball[ballSizes.length];
        for (int i = 0; i < ballSizes.length; i++) {
            int rangeX = rand.nextInt(FRAME_SIZE - 2 * ballSizes[i]) + ballSizes[i] + 1;
            int rangeY = rand.nextInt(FRAME_SIZE - 2 * ballSizes[i]) + ballSizes[i] + 1;
            balls[i] = new Ball(rangeX, rangeY, ballSizes[i], Color.BLACK);
            int speed;
            if (ballSizes[i] >= 50) {
                speed = 5;
            } else {
                speed = 200 / ballSizes[i];
            }
            balls[i].setVelocity(Velocity.fromAngleAndSpeed(rand.nextInt(360), speed));
        }
        while (true) {
            //change ball's direction when it is on the edge
            DrawSurface d = gui.getDrawSurface();
            for (Ball ball : balls) {
                int[] outerLimits = {0, FRAME_SIZE, 0, FRAME_SIZE};
                ball.moveOneStep(outerLimits);
                ball.drawOn(d);
            }
            gui.show(d);
            sleeper.sleepFor(50); // wait for 50 milliseconds.
        }
    }

    /**
     * Main function parse command line arguments into integers representing ball sizes and runs drawAnimation
     * @param args command line arguments representing ball sizes
     */
    public static void main(String[] args) {
        int[] ballSizes = new int[args.length];
        for (int i = 0; i < ballSizes.length; i++) {
            ballSizes[i] = Integer.parseInt(args[i]);
        }
        drawAnimation(ballSizes);

    }
}
