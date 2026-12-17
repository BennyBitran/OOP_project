/**
 * Collision contract for solid game objects that deflect a {@link Ball}.
 */
public interface Collidable {
    /**
     * @return the collision bounding rectangle of this object
     */
    Rectangle getCollisionRectangle();

    /**
     * Notify the object that {@code hitter} collided with it at {@code collisionPoint}
     * with {@code currentVelocity}.
     *
     * @param hitter          the colliding ball
     * @param collisionPoint  impact point on the collision rectangle
     * @param currentVelocity incoming ball velocity
     * @return expected outgoing velocity after the collision
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}
