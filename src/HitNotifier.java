/**
 * Observable interface for objects that notify {@link HitListener} observers on collision.
 */
public interface HitNotifier {
    /**
     * Register a listener for hit events.
     *
     * @param hl listener to add
     */
    void addHitListener(HitListener hl);

    /**
     * Unregister a listener from hit events.
     *
     * @param hl listener to remove
     */
    void removeHitListener(HitListener hl);
}
