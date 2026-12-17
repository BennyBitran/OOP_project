// Benny Bitran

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
public class Ball implements Sprite {
    //MARGIN_OF_ERROR final argument is used in order to enlarge small balls abstract radius
    //since small and fast balls jump over the line and don't bounce back
    private static final double EPSILON = 0.000001;
    public static final int MARGIN_OF_ERROR = 5;
    private Point center;
    private int radius;
    private Color color;
    private Velocity velocity;
    private GameEnvironment environment;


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

    public void setGameEnvironment(GameEnvironment env) {
        this.environment = env;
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

    //DONT FORGET TO JAVADOC THIS METHOD!!
    public void moveOneStep() {
        if (this.velocity == null
                || (this.velocity.getDx() == 0 && this.getVelocity().getDy() == 0)) {
            return;
        }
        if (this.environment == null) {
            this.center = this.velocity.applyToPoint(this.center);
            return;
        }

        Point next = this.velocity.applyToPoint(this.center);
        Line trajectory = new Line(this.center, next);

        CollisionInfo info = this.environment.getClosestCollision(trajectory);

        //no collision
        if (info == null) {
            this.center = next;
            return;
        }

        //collision: move just before impact, and notify with hit()
        final double eps = 1e-6;
        //step back 10% of radius size or minimum 0.05
        final double back = Math.max(0.05, 0.1 * this.getSize());
        double dx = this.velocity.getDx();
        double dy = this.velocity.getDy();
        double speed = Math.sqrt(dx * dx + dy * dy);
        //make ux and uy represent the unit vector for the velocity vector
        //(same direction with size 1)
        double ux = dx / speed, uy = dy / speed;

        Point hit = info.collisionPoint();
        //step 1 epsilon befor the actual collision point to avoid sticking
        this.center = new Point(hit.getX() - ux * back, hit.getY() - uy * back);

        // update velocity based on the collided object
        this.velocity = info.collisionObject().hit(this, hit, this.velocity);
    }

    /**
     * Helper method: check if the ball is impacting a horizontal or vertical Line Instance
     *
     * <p>
     * decided to add a small margin of error since small and fast balls would just jump over lines
     * </p>
     *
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

    private static boolean areEquals(double d1, double d2) {
        return Math.abs(d1 - d2) <= 0.000001;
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
        surface.setColor(Color.BLACK);
        surface.drawCircle(this.getX(), this.getY(), this.getSize());
    }

    public void timePassed() {
        this.moveOneStep();
    }

    public void addToGame(GameLevel g) {
        g.addSprite(this);
    }

    public void removeFromGame(GameLevel g) {
        g.removeSprite(this);
    }
}