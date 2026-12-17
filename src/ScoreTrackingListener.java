/**
 * Increments the player score whenever a block is destroyed.
 */
public class ScoreTrackingListener implements HitListener {
    private final Counter currentScore;

    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        this.currentScore.increase(5);
    }
}
