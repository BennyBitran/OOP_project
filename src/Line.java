// 208665000 Benny Bitran

import java.awt.Color;

import biuoop.DrawSurface;

/**
 * @author Benny Bitran <Bennybitran@gmail.com>
 * Represents a line segment in a 2D Cartesian coordinate system.
 *
 * <p>
 * A line is defined by two endpoints: start and end.
 * Provides functionality to calculate intersections, check if a point lies on the line, if lines intersect, and more.
 * </p>
 * @version 2.0 --updated constructor so start and end are set and unchanged
 * @since 2024-12-28
 */
public class Line {
    private static final double EPSILON = 0.000001;
    private Point start;
    private Point end;

    /**
     * Constructor -- gets two points and sets one to be the start and other to be the end.
     * Update (2.0) -- start and end are set as an ordered coupled. the order matter and stays.
     *
     * @param p1 point 1
     * @param p2 point 2
     */
    public Line(Point p1, Point p2) {
        this.start = new Point(p1.getX(), p1.getY());
        this.end = new Point(p2.getX(), p2.getY());
    }

    /**
     * Overload constructor -- sends coordinates to primary constructor
     *
     * @param x1 point 1 x value
     * @param y1 point 1 y value
     * @param x2 point 2 x value
     * @param y2 point 2 y value
     */
    public Line(double x1, double y1, double x2, double y2) {
        this(new Point(x1, y1), new Point(x2, y2));
    }

    /**
     * calls distance method from point class.
     *
     * @return distance between start and end
     */
    public double length() {
        return start.distance(end);
    }

    /**
     * Calculate the middle point of the line
     *
     * @return New Point with X and Y values of the middle of the line
     */
    public Point getMiddlePoint() {
        double midX = (this.start.getX() + this.end.getX()) / 2;
        double midY = (this.start.getY() + this.end.getY()) / 2;
        return new Point(midX, midY);
    }

    /**
     * @return the start point of the line
     */
    public Point start() {
        return start;
    }

    /**
     * @return the end point of the line
     */
    public Point end() {
        return end;
    }

    /**
     * compare two doubles using a threshold EPSILON
     *
     * @param d1 first double
     * @param d2 second double
     * @return true if absolute value is less than threshold
     */
    private static boolean areEquals(double d1, double d2) {
        return Math.abs(d1 - d2) <= EPSILON;
    }

    /**
     * Calculate slope in case dX is not 0. if dx is 0 will get runtime error.
     *
     * @return dY/dX
     */
    private double slope() {
        return ((this.end.getY() - this.start.getY()) / (this.end.getX() - this.start.getX()));
    }

    /**
     * @return true if start point is equal to end point, false elsewhere
     */
    private boolean isPoint() {
        return this.start.equals(this.end);
    }

    /**
     * Checks if a point is on a line section
     *
     * @param p the Point to check if it's on the Line object
     * @return boolean value if the point is on the line
     */
    public boolean isPointOnLine(Point p) {
        double minX = Math.min(this.start.getX(), this.end.getX());
        double maxX = Math.max(this.start.getX(), this.end.getX());
        double minY = Math.min(this.start.getY(), this.end.getY());
        double maxY = Math.max(this.start.getY(), this.end.getY());
        //if p is out of the line's scope - return false
        if (p.getX() + EPSILON < minX || p.getX() > maxX + EPSILON
                || p.getY() > maxY + EPSILON || p.getY() + EPSILON < minY) {
            return false;
        }
        double dx = this.end.getX() - this.start.getX();
        double dy = this.end.getY() - this.start.getY();
        // If the line is vertical, check if x is the same and y is in range
        if (Math.abs(dx) <= EPSILON) {
            return Math.abs(p.getX() - this.start.getX()) < EPSILON;
        }

        double m = this.slope();
        double b = this.start.getY() - (m * this.start.getX());
        return areEquals(p.getY(), (m * p.getX() + b));
    }

    /**
     * Checks if two lines intersect in their section.
     *
     * <p>
     * Function checks edge cases where one or two of the lines are vertical
     * (and the slope cannon be calculated using the slope() function)
     * when they have same slope and when they continue each other by the point.
     * </p>
     *
     * @param other is the second line to cross-check intersection
     * @return boolean value regarding if intersection between two lines exist
     */
    public boolean isIntersecting(Line other) { //UPDATE --not relying on ordered start and end
        double x1 = Math.min(this.start.getX(), this.end.getX());
        double y1 = Math.min(this.start.getY(), this.end.getY());
        double x2 = Math.max(this.start.getX(), this.end.getX());
        double y2 = Math.max(this.start.getY(), this.end.getY());
        double x3 = Math.min(other.start.getX(), other.end.getX());
        double y3 = Math.min(other.start.getY(), other.end.getY());
        double x4 = Math.max(other.start.getX(), other.end.getX());
        double y4 = Math.max(other.start.getY(), other.end.getY());

        if (this.isPoint()) {
            return other.isPointOnLine(new Point(this.start.getX(), this.start.getY()));
        }
        if (other.isPoint()) {
            return this.isPointOnLine(new Point(other.start.getX(), other.start.getY()));
        }
        // Check if lines are out of each other's range
        if (x1 > x4 + EPSILON || x2 + EPSILON < x3) {
            return false;
        }
        if (y2 + EPSILON < y3 || y1 > y4 + EPSILON) {
            return false;
        }
        double dX1 = this.end.getX() - this.start.getX();
        double dX2 = other.end.getX() - other.start.getX();
        // Case: both lines are vertical (dX is 0)
        if (areEquals(dX1, 0) && areEquals(dX2, 0)) {
            if (areEquals(this.start.getX(), other.start.getX())) {
                // Both are on the same x value, check if lines overlap
                return Math.max(y1, y3) - EPSILON <= Math.min(y2, y4);
            }
            return false;
        }
        //case: only one of the lines is vertical
        if (areEquals(x1, x2) || areEquals(x3, x4)) {
            Line vertical;
            Line nonVertical;
            if (areEquals(x1, x2)) {
                vertical = this;
                nonVertical = other;
            } else {
                vertical = other;
                nonVertical = this;
            }
            //check if the vertical line is outside of other's line X values
            if (vertical.start.getX() < Math.min(nonVertical.start.getX(), nonVertical.end.getX()) - EPSILON
                    || vertical.start.getX() > Math.max(nonVertical.start.getX(), nonVertical.end.getX()) + EPSILON) {
                return false;
            }
            //check non-vertical line y value on the vertical line x value to check if they intersect
            double b = nonVertical.end.getY() - (nonVertical.end.getX() * nonVertical.slope());
            double y = (nonVertical.slope() * vertical.start.getX()) + b;
            double vyMin = Math.min(vertical.start.getY(), vertical.end.getY());
            double vyMax = Math.max(vertical.start.getY(), vertical.end.getY());
            //return if the y intersection value is in between the others y range
            return (y >= vyMin - EPSILON && y <= vyMax + EPSILON);
        }
        // Case: both lines are not vertical, so slopes can be calculated using slope()
        double slope1 = this.slope();
        double slope2 = other.slope();
        //find Y-intercepts for both lines
        double b1 = this.start.getY() - (this.start.getX() * slope1);
        double b2 = other.end.getY() - (other.end.getX() * slope2);
        //case: lines are parallel --check if they overlap
        if (areEquals(slope1, slope2)) {
            if (areEquals(b1, b2)) {
                return Math.max(x1, x3) - Math.min(x2, x4) <= EPSILON;
            }
            return false;
        }
        //Non-parallel infinite lines always intersect
        //find intersection point of the infinite lines
        //Check point is on both lines (using isPointOnLine())
        double intersectX = (b2 - b1) / (slope1 - slope2);
        Point p = new Point(intersectX, slope1 * intersectX + b1);
        return this.isPointOnLine(p) && other.isPointOnLine(p);
    }

    /**
     * checks if two other lines intersect with "this" line using isIntersecting() function
     *
     * @param other1 first line to check intersection
     * @param other2 second line to check intersection
     * @return true if "this" intersects with two other lines
     */
    public boolean isIntersecting(Line other1, Line other2) {
        return (this.isIntersecting(other1) && this.isIntersecting(other2));
    }

    /**
     * Finds the intersection point if the lines intersect in one point exactly, and null otherwise.
     * Update 2.0 --doesn't assume start and end are ordered
     *
     * @param other is the line to find intersection point with
     * @return the intersection point if the lines intersect, and null if they don't intersect or share a section
     */
    public Point intersectionWith(Line other) {
        // If lines don't intersect, return null
        if (!this.isIntersecting(other)) {
            return null;
        }
        //now we know for sure lines intersect

        // If lines are identical, return null (no single intersection point)
        if (this.equals(other)) {
            return null;
        }
        double x1 = this.start.getX();
        double y1 = this.start.getY();
        double x2 = this.end.getX();
        double y2 = this.end.getY();
        double x3 = other.start.getX();
        double y3 = other.start.getY();
        double x4 = other.end.getX();
        double y4 = other.end.getY();
        double dX1 = x2 - x1;
        double dX2 = x4 - x3;

        // Case: Both lines are vertical
        if (areEquals(dX1, 0) && areEquals(dX2, 0)) {
            if (areEquals(x1, x3)) {    //lines are on the same x value
                //check if lines extend each other
                if (areEquals(Math.min(y1, y2), Math.max(y3, y4))) {
                    return new Point(x1, Math.min(y1, y2));
                }
                if (areEquals(Math.max(y1, y2), Math.min(y3, y4))) {
                    return new Point(x1, Math.max(y1, y2));
                }
            }
            return null;
        }
        // Case: One line is vertical
        if (areEquals(dX1, 0) || areEquals(dX2, 0)) {
            Line vertical;
            Line nonVertical;
            if (areEquals(dX1, 0)) {
                vertical = this;
                nonVertical = other;
            } else {
                vertical = other;
                nonVertical = this;
            }
            //calculate intersection point as if lines are infinite
            //no need to check if the point is on the line since we know lines intersect.
            double b = nonVertical.start.getY() - (nonVertical.start.getX() * nonVertical.slope());
            double y = (nonVertical.slope() * vertical.start.getX()) + b;
            return new Point(vertical.start.getX(), y);
        }
        //case: both lines are not vertical (dX=/=0)
        double slope1 = (y2 - y1) / dX1;
        double slope2 = (y4 - y3) / dX2;
        double b1 = y1 - (slope1 * x1);
        double b2 = y3 - (slope2 * x3);
        // Case: lines are parallel --return a point iff there's a single intersection point
        //if lines overlap - return null
        if (areEquals(slope1, slope2)) {
            if (this.start.equals(other.start) || this.start.equals(other.end)) {
                return this.start;
            }
            if (this.end.equals(other.start) || this.end.equals(other.end)) {
                return this.end;
            }
            return null;
        }
        //case: lines are not vertical or parallel AND they intersect.
        //simply calculate intersection point as if lines are infinite
        double intersectX = (b2 - b1) / (slope1 - slope2);
        double intersectY = slope1 * intersectX + b1;
        return new Point(intersectX, intersectY);
    }

    /**
     * checks if two lines share same start and end point
     * update 2.0 - start and end are unordered
     *
     * @param other line to check if equals
     * @return true if they are the same section
     */
    public boolean equals(Line other) {
        return (this.start.equals(other.start) && this.end.equals(other.end)) ||
                (this.start.equals(other.end) && this.end.equals(other.start));
    }

    /**
     * draws the line on surface d with color c
     *
     * @param c is the color for the line
     * @param d is the surface to draw on
     */
    public void drawOn(Color c, DrawSurface d) {
        d.setColor(c);
        d.drawLine((int) this.start.getX(), (int) this.start.getY(), (int) this.end.getX(), (int) this.end.getY());
    }

    /**
     * find the closest intersection point to the start point of the line
     * returns null if no intersection found
     *
     * @param rect is the rectangle
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        //get a list of intersection points of line with rect
        java.util.List<Point> intersections = rect.intersectionPoints(this);
        if (intersections.isEmpty()) {
            return null;
        }

        Point closest = intersections.get(0);
        double minDist = this.start().distance(closest);

        for (int i = 1; i < intersections.size(); i++) {
            Point p = intersections.get(i);
            double dist = this.start().distance(p);
            if (dist < minDist) {
                minDist = dist;
                closest = p;
            }
        }
        return closest;
    }

    /*
    //TEST
    public static void main(String[] args) {
        Line l1 = new Line(0, 10, 0, 0);
        Point p = new Point(0, 0);
        System.out.println(l1.isPointOnLine(p));
    }

     */
}
