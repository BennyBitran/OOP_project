import java.util.ArrayList;
import java.util.List;

import biuoop.DrawSurface;


public class SpriteCollection {
    private List<Sprite> sprites;

    public SpriteCollection() {
        this.sprites = new ArrayList<>();
    }

    public void addSprite(Sprite s) {
        this.sprites.add(s);
    }

    public void notifyAllTimePassed() {
        //iterate over a copy so we won't get an exception for modification while iterating
        for (Sprite s : new ArrayList<>(this.sprites)) {
            s.timePassed();
        }
    }

    public void drawAllOn(DrawSurface d) {
        for (Sprite s : this.sprites) {
            s.drawOn(d);
        }
    }
}
