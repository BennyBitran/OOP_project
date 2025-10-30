// 208665000 Benny Bitran

import biuoop.GUI;
import biuoop.DrawSurface;

import java.util.Random;
import java.awt.Color;

/**
 * @author Benny Bitran <Bennybitran@gmail.com>
 * This class demonstrates and uses in practice Point and Line Classes.
 *
 * <p>
 * In this class we create a GUI and 10 random lines in that field.
 * For each line we draw the middle point (in blue) and itersections with all other lines (in red)
 * Then we check for triangles and draw them in green.
 * </p>
 *
 * @version 1.0
 * @since 2024-12-28
 */
public class AbstractArtDrawing {
    private static final int RADIUS = 3;
    private static final int NUM_OF_LINES = 10;
    private static final int WIDTH = 400;
    private static final int HEIGHT = 300;

    /**
     * get 4 random values in range (0,0)-(400,300)
     *
     * @return A line with random start and end points inside the GUI range
     */
    public Line generateRandomLine() {
        Random rand = new Random();
        double x1 = rand.nextDouble(WIDTH);
        double x2 = rand.nextDouble(WIDTH);
        double y1 = rand.nextDouble(HEIGHT);
        double y2 = rand.nextDouble(HEIGHT);
        return new Line(x1, y1, x2, y2);
    }

    /**
     * generates a set of 10 random lines
     *
     * @return A Line array of 10 newly generated random lines
     */
    public Line[] generateTenRandomLines() {
        Line[] lines = new Line[NUM_OF_LINES];
        for (int i = 0; i < lines.length; i++) {
            lines[i] = generateRandomLine();
        }
        return lines;
    }

    /**
     * gets an array of lines and draws it on the surface d
     *
     * @param lines array of lines to draw
     * @param d     surface to draw on
     */
    public void drawLinesArray(Line[] lines, DrawSurface d) {
        for (Line l : lines) {
            l.drawOn(Color.BLACK, d);
        }
    }

    /**
     * Draws middle point of each line
     *
     * <p>
     * note: blue points need to be above green triangles, hence the split between functions
     * </p>
     *
     * @param lines array of lines to draw their middle points.
     * @param d     surface of the GUI
     */
    public void drawMiddlePoint(Line[] lines, DrawSurface d) {
        Point middle;
        for (Line l : lines) {
            middle = l.getMiddlePoint();
            d.setColor(Color.BLUE);
            d.fillCircle((int) middle.getX(), (int) middle.getY(), RADIUS);
        }
    }

    /**
     * Draws a green triangle given its three vertices
     *
     * @param p1 point 1
     * @param p2 point 2
     * @param p3 point 3
     * @param d  surface of the GUI
     */
    public void drawGreenTriangle(Point p1, Point p2, Point p3, DrawSurface d) {
        Line l1 = new Line(p1, p2);
        Line l2 = new Line(p2, p3);
        Line l3 = new Line(p3, p1);
        l1.drawOn(Color.GREEN, d);
        l2.drawOn(Color.GREEN, d);
        l3.drawOn(Color.GREEN, d);
    }

    /**
     * finds all sets of three lines that intersects with each other (triangles) and draws them in green
     *
     * @param lines array of lines
     * @param d     surface of the GUI
     */
    public void findAndDrawGreenTriangles(Line[] lines, DrawSurface d) {
        Point p1, p2, p3;
        for (int i = 0; i < lines.length; i++) {
            for (int j = i + 1; j < lines.length; j++) {
                p1 = lines[i].intersectionWith(lines[j]);
                if (p1 != null) {
                    for (int k = j + 1; k < lines.length; k++) {
                        p2 = lines[k].intersectionWith(lines[i]);
                        p3 = lines[k].intersectionWith(lines[j]);
                        if (p2 != null && p3 != null) {
                            drawGreenTriangle(p1, p2, p3, d);
                        }
                        p2 = null;
                        p3 = null;
                    }
                    p1 = null;
                }
            }
        }
    }

    /**
     * Draws all intersection points between the lines of the array in RED.
     *
     * <p>
     * note: it's important to split methods in order to get red dots above black and green lines.
     * </p>
     *
     * @param lines array of lines
     * @param d     surface of the GUI
     */
    public void drawIntersections(Line[] lines, DrawSurface d) {
        for (int i = 0; i < lines.length; i++) {
            for (int j = i + 1; j < lines.length; j++) {
                Point p = lines[i].intersectionWith(lines[j]);
                if (p != null) {
                    d.setColor(Color.RED);
                    d.fillCircle((int) p.getX(), (int) p.getY(), RADIUS);
                }
                p = null;
            }
        }
    }

    /**
     * Method runs the rest of the class's methods
     *
     * <p>
     * It creates:
     * - A GUI (possible to change size easily)
     * - Creates a surface to draw on
     * - Generates 10 random lines inside the GUI
     * - Draws these 10 lines in black
     * - Draws all triangles in green over black lines
     * - Draws all intersection points in red (over black and green lines)
     * - Draws middle points in blue (above all other drawings)
     * - Finally it shows the surface
     * </p>
     */
    public void run() {
        GUI gui = new GUI("Abstract Lines Drawing", WIDTH, HEIGHT);
        DrawSurface d = gui.getDrawSurface();
        Line[] lines = generateTenRandomLines();
        drawLinesArray(lines, d);
        findAndDrawGreenTriangles(lines, d);
        drawMiddlePoint(lines, d);
        drawIntersections(lines, d);
        gui.show(d);
    }

    /**
     * Main program creates an instance of the class and runs the run method
     *
     * @param args command line arguments -- not used.
     */
    public static void main(String[] args) {
        AbstractArtDrawing run = new AbstractArtDrawing();
        run.run();

    }
}