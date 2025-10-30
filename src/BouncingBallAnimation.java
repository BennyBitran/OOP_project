// 208665000 Benny Bitran

import biuoop.GUI;
import biuoop.DrawSurface;

import java.awt.Color;

/**
 * @author Benny Bitran <Bennybitran@gmail.com>
 * Demonstrates usages of class ball and velocity by building a new GUI and let the ball bounce off its edges
 * @version 1.0
 * @since 2024-12-28
 */
public class BouncingBallAnimation {
    /**
     * function demonstrates functionality of Ball and Velocity classes
     *
     * <p>
     * builds a GUI with a pre-set size of 200*200, creates a new ball with its starting position,
     * fixed size radius 30, colored black. It sets its velocity and runs a while loop that each 50ms it moves the
     * ball in the direction of its velocity. if the ball hits GUI edges it bounces off them.
     * </p>
     * @param start is the starting point of ball's center
     * @param dx    delta x in balls position (x axis velocity vector)
     * @param dy    delta y in balls position (y axis velocity vector)
     */
    static private void drawAnimation(Point start, double dx, double dy) {
        GUI gui = new GUI("title", 200, 200);
        biuoop.Sleeper sleeper = new biuoop.Sleeper();
        Ball ball = new Ball((int) start.getX(), (int) start.getY(), 30, Color.BLACK);
        ball.setVelocity(dx, dy);
        while (true) {
            DrawSurface d = gui.getDrawSurface();
            int[] outerLimits = {0, 200, 0, 200};
            //change ball's direction when it hits the edge
            ball.moveOneStep(outerLimits);
            ball.drawOn(d);
            gui.show(d);
            sleeper.sleepFor(50); // wait for 50 milliseconds.
        }
    }

    /**
     * Main function parse command line arguments into integers and run drawAnimation with command line arguments
     * @param args command line arguments should represent its starting position and velocity
     */
    public static void main(String[] args) {
        /* TEST
        int[] intArgs = new int[args.length];
        for (int i = 0; i < intArgs.length; i++) {
            intArgs[i] = Integer.parseInt(args[i]);
        }
        drawAnimation(new Point(intArgs[0], intArgs[1]), intArgs[2], intArgs[3]);
         */
        drawAnimation(new Point(5,5),7,3);



    }
}
