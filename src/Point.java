// 208665000 Benny Bitran

/**
 * @author Benny Bitran <Bennybitran@gmail.com>
 * represent a point in a 2D Cartesian coordinate system.
 * @version 1.0
 * @since 2024-12-28
 */
public class Point {
    private double x;
    private double y;

    /** Constructor
     * @param x is the x value of the point on the (R,R) field
     * @param y is the y value of the point on the (R,R) field */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /** calculates the distance of this point to the other point
     * @param other is the second point to calculate distance from "this" instance
     * @return distance between the two points using Pythagoras formula. */
    public double distance(Point other) {
        double deltaX = this.x - other.getX();
        double deltaY = this.y - other.getY();
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    /** checks if the points are equal with a threshold of 0.0000001
     * @param other is the second point to check if equals
     * @return true if this has same x and y values as other. */
    public boolean equals(Point other) {
        double threshold = 0.000001;
        return Math.abs(this.getX() - other.getX()) < threshold && Math.abs(this.getY() - other.getY()) < threshold;
    }

    /** allows access to x value
     * @return x value of the point */
    public double getX() {
        return x;
    }

    /** allows access to y value
     * @return y value of the point */
    public double getY() {
        return y;
    }

    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
}
