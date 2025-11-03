// 208665000 Benny Bitran

/**
 * @author Benny Bitran <Bennybitran@gmail.com>
 * Velocity represents the change in X and Y axes of any object.
 * @version 1.0
 * @since 2024-12-28
 */
public class Velocity {
    private double dx;
    private double dy;

    /**
     * creates an instance of velocity from given direction and speed and converts it into dx and dy
     * @param angle direction of the vector
     * @param speed size of the vector
     * @return a new instance of Velocity built from the given direction and speed
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double rad = Math.toRadians(angle);
        double dx = speed * Math.sin(rad);
        double dy = -speed * Math.cos(rad); // minus: up = negative screen y
        return new Velocity(dx, dy);
    }

    /**
     * Constructor from dx and dy
      * @param dx delta x
     * @param dy delta y
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * @return delta x
     */
    public double getDx() {
        return this.dx;
    }

    /**
     * @return delta y
     */
    public double getDy() {
        return this.dy;
    }

    /**
     * applies to a point instances velocity.
     * @param p point to apply velocity
     * @return a new point in the new position
     */
    public Point applyToPoint(Point p) {
        return new Point(p.getX() + dx, p.getY() + dy);
    }

    /**
     * @return velocity vector size
     */
    public double getVelocitySize() {
        return Math.sqrt(dx * dx + dy * dy);
    }
}