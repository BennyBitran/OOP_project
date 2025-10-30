// 208665000 Benny Bitran

import java.awt.Color;

import biuoop.DrawSurface;

/**
 * @author Benny Bitran <Bennybitran@gmail.com>
 * This Class represents a Ball.
 *
 * <p>
 * A ball has a center point, Radius and a velocity.
 * A ball can bounce and needs to bounce off its outer limits, and from inner boxes if there are any.
 * </p>
 * @version 1.0
 * @since 2024-12-28
 */
public class Ball {
    //MARGIN_OF_ERROR final argument is used in order to enlarge small balls abstract radius
    //since small and fast balls jump over the line and don't bounce back
    private static final double EPSILON = 0.000001;
    public static final int MARGIN_OF_ERROR = 5;
    private Point center;
    private int radius;
    private Color color;
    private Velocity velocity;

    /**
     * Constructor
     *
     * @param center of the ball
     * @param r      radius
     * @param color  color filling of the ball
     */
    public Ball(Point center, int r, Color color) {
        this.center = center;
        this.radius = r;
        this.color = color;
        this.velocity = new Velocity(0, 0);
    }

    /**
     * second constructor
     *
     * @param x     value of the center of the ball
     * @param y     value of the center of the ball
     * @param r     radius
     * @param color color filling of the ball
     */
    public Ball(int x, int y, int r, Color color) {
        this(new Point((double) x, (double) y), r, color);
    }

    /**
     * allows to set the balls velocity
     *
     * @param v is the new velocity
     */
    public void setVelocity(Velocity v) {
        this.velocity = v;
    }

    /**
     * second way to set velocity by passing specific delta x and y (representing velocity vector)
     *
     * @param dx delta x
     * @param dy delta y
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * @return velocity instance
     */
    public Velocity getVelocity() {
        return velocity;
    }

    private static boolean areEquals(double d1, double d2) {
        return Math.abs(d1 - d2) <= 0.000001;
    }

    /**
     * moves the ball one step in the direction of its velocity inside its outer frame (ignoring inner boxes)
     *
     * <p>
     * important note: array values needs to be arranged in the following manner: {left x, right x, bottom y, top y}
     * </p>
     *
     * @param outerLimits array of integers representing outer edges of its perimeter
     */
    public void moveOneStep(int[] outerLimits) {
        //change velocity's direction (bounce) if the ball hits outer limits
        this.bounceOffExternalBox(outerLimits);
        //apply velocity (a single step) to the ball
        this.center = this.getVelocity().applyToPoint(this.center);
    }

    /**
     * moves the ball one step in the direction of its velocity, bouncing off outer perimeter and inner boxes
     *
     * <p>
     * important note: same as before, array values needs to be arranged in the following manner:
     * {left x, right x, bottom y, top y}
     * </p>
     *
     * @param outerLimits array of integers representing outer edges of its perimeter
     * @param squares     array of arrays of integers representing inner boxes to bounce off
     */
    public void moveOneStepWithRectangles(int[] outerLimits, int[][] squares) {
        //check outer limits
        this.bounceOffExternalBox(outerLimits);
        //for each inner box (square) passed to the function -- check if the ball needs to bounce off it
        for (int[] square : squares) {
            this.bounceOffInternalBox(square);
        }
        this.center = this.getVelocity().applyToPoint(this.center);
    }

    /**
     * Change balls velocity's direction in case of impact with outer limits
     *
     * <p>
     * note: external box is the easier case where we need to check distance from center of the ball
     * only in the horizontal and vertical planes.
     * </p>
     * @param outerLimits array representing outer limits of the perimeter
     */
    public void bounceOffExternalBox(int[] outerLimits) {
        int r = this.radius;
        //in case ball can jump further than twice its size, it means he can skip over a line
        if (this.velocity.getVelocitySize() > r * 2) {
            //in that case -- add a margin of error
            r += MARGIN_OF_ERROR;
        }
        //check if ball is intersecting a line and its direction is into that edge
        if ((this.getX() <= outerLimits[0] + r && this.getVelocity().getDx() < 0)
                || (this.getX() >= outerLimits[1] - r && this.getVelocity().getDx() > 0)) {
            this.setVelocity(-this.getVelocity().getDx(), this.getVelocity().getDy());
        }
        if ((this.getY() <= outerLimits[2] + r && this.getVelocity().getDy() < 0)
                || (this.getY() >= outerLimits[3] - r && this.getVelocity().getDy() > 0)) {
            this.setVelocity(this.getVelocity().getDx(), -this.getVelocity().getDy());
        }
    }

    /**
     * Helper method: check if the ball is impacting a horizontal or vertical Line Instance
     *
     * <p>
     * decided to add a small margin of error since small and fast balls would just jump over lines
     *</p>
     * @param line to check intersection with the ball
     * @return True if lines intersect, false otherwise
     */
    public boolean isIntersectingWithLine(Line line) {
        double x1 = line.start().getX();
        double y1 = line.start().getY();
        double x2 = line.end().getX();
        double y2 = line.end().getY();
        //c is for center of the ball
        double cx = this.center.getX();
        double cy = this.center.getY();
        int r = this.radius;
        if (this.velocity.getVelocitySize() > r * 2) {
            //in that case -- add a margin of error
            r += MARGIN_OF_ERROR;
        }

        //if line is horizontal
        if (areEquals(y1, y2)) {
            //if the center is within line's x range
            if (cx >= x1 - EPSILON && cx <= x2 + EPSILON) {
                //return true if the line is within reach (distance is less or equal to radius)
                return Math.abs(cy - y1) - EPSILON <= r;
            }
        }
        //if line is vertical
        if (areEquals(x1, x2)) {
            //if the center is within line's y range
            if (cy >= y1 - EPSILON && cy <= y2 + EPSILON) {
                return Math.abs(cx - x1) - EPSILON <= r;
            }
        }
        //check if the ball is close to line's edges
        double distanceToStart = this.center.distance(line.start());
        double distanceToEnd = this.center.distance(line.end());
        return distanceToStart - EPSILON <= r || distanceToEnd - EPSILON <= r;
    }

    /**
     * Changes ball's velocity if intersecting with square's border
     *
     * <p>
     * note: the case of internal boxes is more complex than the external since we need to check intersection from
     * all directions. hence it uses a helper method (isIntersectingWithLine)
     * </p>
     * @param square is an array of integers representing an internal rectangle that the ball needs to bounce off it
     */
    private void bounceOffInternalBox(int[] square) {
        Line left = new Line(square[0], square[3], square[0], square[2]);
        Line right = new Line(square[1], square[2], square[1], square[3]);
        Line top = new Line(square[1], square[3], square[0], square[3]);
        Line bottom = new Line(square[1], square[2], square[0], square[2]);
        if (this.isIntersectingWithLine(left) && this.getVelocity().getDx() > 0) {
            this.setVelocity(-this.getVelocity().getDx(), this.getVelocity().getDy());
        }
        if (this.isIntersectingWithLine(right) && this.getVelocity().getDx() < 0) {
            this.setVelocity(-this.getVelocity().getDx(), this.getVelocity().getDy());
        }
        if (this.isIntersectingWithLine(top) && this.getVelocity().getDy() < 0) {
            this.setVelocity(this.getVelocity().getDx(), -this.getVelocity().getDy());
        }
        if (this.isIntersectingWithLine(bottom) && this.getVelocity().getDy() > 0) {
            this.setVelocity(this.getVelocity().getDx(), -this.getVelocity().getDy());
        }
    }

    /**
     * @return center's X value
     */
    public int getX() {
        return (int) this.center.getX();
    }

    /**
     * @return center's Y value
     */
    public int getY() {
        return (int) this.center.getY();
    }

    /**
     * @return Balls radius
     */
    public int getSize() {
        return this.radius;
    }

    /**
     * @return balls color
     */
    public java.awt.Color getColor() {
        return this.color;
    }

    /**
     * Draws the ball on a given surface
     *
     * @param surface is the surface of the GUI to draw onto
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle(this.getX(), this.getY(), this.getSize());
    }
}