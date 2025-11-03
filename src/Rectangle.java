public class Rectangle {
    private double width;
    private double height;
    private Point upperLeft;

    //main constructor
    // Create a new rectangle with location and width/height.
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
    }

    // Return a (possibly empty) List of intersection points
    // with the specified line.
    public java.util.List<Point> intersectionPoints(Line line) {
        //max amount of intersections can be 2
        java.util.List<Point> hits = new java.util.ArrayList<>(2);

        double x = upperLeft.getX();
        double y = upperLeft.getY();
        double w = width, h = height;

        Point ul = upperLeft;
        Point ur = new Point(x + w, y);
        Point ll = new Point(x, y + h);
        Point lr = new Point(x + w, y + h);

        Line[] edges = {
                new Line(ul, ur), // top
                new Line(ur, lr), // right
                new Line(lr, ll), // bottom
                new Line(ll, ul)  // left
        };

        for (Line edge : edges) {
            Point p = line.intersectionWith(edge);
            if (p != null && !hits.contains(p)) {
                hits.add(p); // deduple corners via Point.equals
            }
        }
        return hits;
    }

    // Return the width and height of the rectangle
    public double getWidth() {
        return this.width;
    }

    public double getHeight() {
        return this.height;
    }

    //returns the upper-left point of the rectangle
    public Point getUpperLeft() {
        return this.upperLeft;
    }
}
