import biuoop.DrawSurface;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Collidable rectangular block that notifies registered {@link HitListener} observers on impact.
 */
public class Block implements Collidable, Sprite, HitNotifier {
    private final Rectangle rect;
    private final Color color;
    private final List<HitListener> hitListeners = new ArrayList<>();

    public Block(Rectangle rect, Color color) {
        this.rect = rect;
        this.color = color;
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return this.rect;
    }

    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();

        double leftX = rect.getUpperLeft().getX();
        double rightX = leftX + rect.getWidth();
        double topY = rect.getUpperLeft().getY();
        double bottomY = topY + rect.getHeight();
        double eps = 1e-3;

        double x = collisionPoint.getX();
        double y = collisionPoint.getY();

        boolean onLeft = x <= leftX + eps && y >= topY - eps && y <= bottomY + eps;
        boolean onRight = x >= rightX - eps && y >= topY - eps && y <= bottomY + eps;
        boolean onTop = y <= topY + eps && x >= leftX - eps && x <= rightX + eps;
        boolean onBottom = y >= bottomY - eps && x >= leftX - eps && x <= rightX + eps;

        if (onLeft || onRight) {
            dx = -dx;
        }
        if (onTop || onBottom) {
            dy = -dy;
        }

        this.notifyHit(hitter);
        return new Velocity(dx, dy);
    }

    private void notifyHit(Ball hitter) {
        List<HitListener> listeners = new ArrayList<>(this.hitListeners);
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }

    @Override
    public void addHitListener(HitListener hl) {
        this.hitListeners.add(hl);
    }

    @Override
    public void removeHitListener(HitListener hl) {
        this.hitListeners.remove(hl);
    }

    public Color getColor() {
        return this.color;
    }

    @Override
    public void drawOn(DrawSurface d) {
        int x = (int) Math.round(rect.getUpperLeft().getX());
        int y = (int) Math.round(rect.getUpperLeft().getY());
        int w = (int) Math.round(rect.getWidth());
        int h = (int) Math.round(rect.getHeight());
        d.setColor(this.color);
        d.fillRectangle(x, y, w, h);
        d.setColor(Color.BLACK);
        d.drawRectangle(x, y, w, h);
    }

    @Override
    public void timePassed() {
    }

    public void addToGame(GameLevel gameLevel) {
        gameLevel.addCollidable(this);
        gameLevel.addSprite(this);
    }

    public void removeFromGame(GameLevel gameLevel) {
        gameLevel.removeCollidable(this);
        gameLevel.removeSprite(this);
    }
}
