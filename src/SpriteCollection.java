import java.util.ArrayList;
import java.util.List;

import biuoop.DrawSurface;

/**
 * Manages the active {@link Sprite} instances in a game level.
 */
public class SpriteCollection {
    private final List<Sprite> sprites;

    public SpriteCollection() {
        this.sprites = new ArrayList<>();
    }

    public void addSprite(Sprite s) {
        this.sprites.add(s);
    }

    public void removeSprite(Sprite s) {
        this.sprites.remove(s);
    }

    public void notifyAllTimePassed() {
        for (Sprite s : new ArrayList<>(this.sprites)) {
            s.timePassed();
        }
    }

    public void drawAllOn(DrawSurface d) {
        for (Sprite s : new ArrayList<>(this.sprites)) {
            s.drawOn(d);
        }
    }
}
