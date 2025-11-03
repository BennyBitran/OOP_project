import biuoop.DrawSurface;

import java.awt.Color;

public class Block implements Collidable, Sprite {
    private final Rectangle rect;
    private final Color color;

    public Block(Rectangle rect, Color color) {
        this.rect = rect;
        this.color = color;
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return this.rect;
    }

    @Override
    public Velocity hit(Point collisionPoint, Velocity currentVelocity) {
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();

        double leftX = rect.getUpperLeft().getX();
        double rightX = leftX + rect.getWidth();
        double topY = rect.getUpperLeft().getY();
        double bottomY = topY + rect.getHeight();
        double eps = 1e-3; // a bit larger is safer

        double x = collisionPoint.getX();
        double y = collisionPoint.getY();

        boolean onLeft = x <= leftX + eps && y >= topY - eps && y <= bottomY + eps;
        boolean onRight = x >= rightX - eps && y >= topY - eps && y <= bottomY + eps;
        boolean onTop = y <= topY + eps && x >= leftX - eps && x <= rightX + eps;
        boolean onBottom = y >= bottomY - eps && x >= leftX - eps && x <= rightX + eps;

        boolean hitVertical = onLeft || onRight;
        boolean hitHorizontal = onTop || onBottom;

        if (hitVertical) dx = -dx;
        if (hitHorizontal) dy = -dy;
        return new Velocity(dx, dy);

    }

    public Color getColor() {
        return this.color;
    }

    public void drawOn(DrawSurface d) {
        int x = (int) Math.round(rect.getUpperLeft().getX());
        int y = (int) Math.round(rect.getUpperLeft().getY());
        int w = (int) Math.round(rect.getWidth());
        int h = (int) Math.round(rect.getHeight());
        d.setColor(this.color);
        d.fillRectangle(x, y, w, h);
        d.setColor(Color.BLACK);
        d.drawRectangle(x, y, w,     h);
    }

    public void addToGame(Game g) {
        g.addCollidable(this);
        g.addSprite(this);
    }

    public void timePassed() {
    }
}
