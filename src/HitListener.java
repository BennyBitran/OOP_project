/**
 * Observer notified whenever a {@link Block} is struck by a {@link Ball}.
 */
public interface HitListener {
    /**
     * Called when {@code beingHit} is hit by {@code hitter}.
     *
     * @param beingHit the block that was hit
     * @param hitter   the ball that hit the block
     */
    void hitEvent(Block beingHit, Ball hitter);
}
