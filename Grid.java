import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Grid {
    private final int width;
    private final int height;
    private final Set<Position> obstacles;

    public Grid(int width, int height, Set<Position> obstacles) {
        if(width <= 0 || height <= 0) throw new IllegalArgumentException("Grid size must be positive.");
        this.width = width;
        this.height = height;
        this.obstacles = obstacles == null ? new HashSet<>() : new HashSet<>(obstacles);
    }

    public boolean isObstacleAt(Position pos) { return obstacles.contains(pos); }

    public boolean isWithinBounds(Position pos) {
        return pos.getX() >= 0 && pos.getX() < width && pos.getY() >= 0 && pos.getY() < height;
    }

    public Set<Position> getObstacles() { return Collections.unmodifiableSet(obstacles); }
}
