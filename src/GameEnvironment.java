import java.util.ArrayList;
import java.util.List;

public class GameEnvironment {

    private final List<Collidable> collidables = new ArrayList<>();

    // add the given collidable to the environment.
    public void addCollidable(Collidable c) {
        collidables.add(c);
    }

    public void removeCollidable(Collidable c) {
        collidables.remove(c);
    }
    public CollisionInfo getClosestCollision(Line trajectory){
        CollisionInfo closestCollision = null;
        double closestDist = Double.POSITIVE_INFINITY;

        for (Collidable c : collidables) {
            Point p = trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle());
            if (p != null) {
                double dist = trajectory.start().distance(p);
                if (dist < closestDist) {
                    closestDist = dist;
                    closestCollision = new CollisionInfo(p, c);
                }
            }
        }
        return closestCollision;
    }
}
