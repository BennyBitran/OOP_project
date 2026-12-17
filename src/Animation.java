import biuoop.DrawSurface;

/**
 * Frame-driven animation contract executed by {@link AnimationRunner}.
 */
public interface Animation {
    /**
     * Render and advance one frame of the animation.
     *
     * @param d drawing surface for the current frame
     */
    void doOneFrame(DrawSurface d);

    /**
     * @return {@code true} when this animation has completed and should stop
     */
    boolean shouldStop();
}
