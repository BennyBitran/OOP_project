public interface Collidable {
    // Return the "collision shape" (position and size) of the object.
    Rectangle getCollisionRectangle();

    // Notify the object that we collided with it at collisionPoint with a given velocity.
    // The return is the new velocity expected after the hit.
    Velocity hit(Point collisionPoint, Velocity currentVelocity);
}
