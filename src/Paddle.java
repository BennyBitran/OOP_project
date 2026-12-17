import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

import java.awt.Color;

public class Paddle implements Sprite, Collidable {
    private Rectangle rect;
    private final Color color;
    private final int leftBound;
    private final int rightBound;
    private final int speed;
    private KeyboardSensor keyboard; // can be null until set

    public Paddle(Rectangle rect, Color color, int leftBound, int rightBound, int speed) {
        this.rect = rect;
        this.color = color;
        this.leftBound = leftBound;
        this.rightBound = rightBound;
        this.speed = speed;
    }

    // optional: wire keyboard after GUI is created
    public void setKeyboard(KeyboardSensor keyboard) {
        this.keyboard = keyboard;
    }

    private void moveLeft() {
        double x = rect.getUpperLeft().getX() - speed;
        double w = rect.getWidth();
        double y = rect.getUpperLeft().getY();

        if (x < leftBound) {
            // wrap to right side
            x = rightBound - w;
        }
        this.rect = new Rectangle(new Point(x, y), w, rect.getHeight());
    }

    private void moveRight() {
        double x = rect.getUpperLeft().getX() + speed;
        double w = rect.getWidth();
        double y = rect.getUpperLeft().getY();
        double maxX = rightBound - w;

        if (x > maxX) {
            // wrap to left side
            x = leftBound;
        }
        this.rect = new Rectangle(new Point(x, y), w, rect.getHeight());
    }


    // Sprite
    @Override
    public void timePassed() {
        if (keyboard == null) return; // no keyboard wired yet
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) moveLeft();
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) moveRight();
    }

    @Override
    public void drawOn(DrawSurface d) {
        int x = (int) Math.round(rect.getUpperLeft().getX());
        int y = (int) Math.round(rect.getUpperLeft().getY());
        int w = (int) Math.round(rect.getWidth());
        int h = (int) Math.round(rect.getHeight());
        d.setColor(color);
        d.fillRectangle(x, y, w, h);
        d.setColor(Color.BLACK);
        d.drawRectangle(x, y, w, h);
    }

    // Collidable
    @Override
    public Rectangle getCollisionRectangle() {
        return rect;
    }

    // "fun" bounce: split top edge into 5 equal regions with different outgoing angles
    // angles (degrees): 300, 330, 0 (pure horizontal reflect), 30, 60
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        double cx = collisionPoint.getX();
        double leftX = rect.getUpperLeft().getX();
        double topY = rect.getUpperLeft().getY();
        double rightX = leftX + rect.getWidth();
        double bottomY = topY + rect.getHeight();

        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();

        boolean hitTop = Math.abs(collisionPoint.getY() - topY) <= 1e-7;
        boolean hitBottom = Math.abs(collisionPoint.getY() - bottomY) <= 1e-7;
        boolean hitLeft = Math.abs(collisionPoint.getX() - leftX) <= 1e-7;
        boolean hitRight = Math.abs(collisionPoint.getX() - rightX) <= 1e-7;

        // side hits flip horizontal
        if (hitLeft || hitRight) return new Velocity(-dx, dy);

        if (hitTop || hitBottom) {
            double speed = Math.hypot(dx, dy);
            if (hitTop) {
                // 5 regions on top edge: 300, 330, straight, 30, 60
                double regionW = rect.getWidth() / 5.0;
                int region = Math.min(4, Math.max(0, (int) ((cx - leftX) / regionW)));
                switch (region) {
                    case 0:
                        return Velocity.fromAngleAndSpeed(300, speed);
                    case 1:
                        return Velocity.fromAngleAndSpeed(330, speed);
                    case 2:
                        return new Velocity(dx, -dy);          // straight reflect
                    case 3:
                        return Velocity.fromAngleAndSpeed(30, speed);
                    default:
                        return Velocity.fromAngleAndSpeed(60, speed);
                }
            } else {
                return new Velocity(dx, -dy); // bottom edge
            }
        }


        return new Velocity(dx, dy); // no change
    }


    public void addToGame(GameLevel g) {
        g.addSprite(this);
        g.addCollidable(this);
    }

    public void removeFromGame(GameLevel g) {
        g.removeSprite(this);
        g.removeCollidable(this);
    }
}
