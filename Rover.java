import java.util.logging.Logger;

public class Rover {
    private static final Logger logger = Logger.getLogger(Rover.class.getName());

    private Position position;
    private Direction direction;
    private final Grid grid;

    public Rover(Position start, Direction direction, Grid grid) throws InvalidPositionException {
        if (!grid.isWithinBounds(start)) throw new InvalidPositionException("Start position out of grid bounds.");
        this.position = start;
        this.direction = direction;
        this.grid = grid;
        logger.info("Rover initialized at " + position + " facing " + direction.getName());
    }

    public void execute(Command command) {
        try {
            command.execute();
        } catch (InvalidPositionException | ObstacleDetectedException ex) {
            logger.warning(ex.getMessage());
        } catch (Exception ex) {
            logger.severe("Unexpected error: " + ex.getMessage());
        }
    }

    public void move() throws InvalidPositionException, ObstacleDetectedException {
        Position next = direction.moveForward(position);
        if (!grid.isWithinBounds(next)) throw new InvalidPositionException("Next move " + next + " is out of bounds.");
        if (grid.isObstacleAt(next)) throw new ObstacleDetectedException("Obstacle detected at " + next);
        position = next;
        logger.info("Moved to " + position);
    }

    public void turnLeft() {
        direction = direction.turnLeft();
        logger.info("Turned Left. Now facing " + direction.getName());
    }

    public void turnRight() {
        direction = direction.turnRight();
        logger.info("Turned Right. Now facing " + direction.getName());
    }

    public String getStatusReport() {
        String report = "Rover is at " + position + " facing " + direction.getName() + ".";
        logger.info("Status Report: " + report);
        return report;
    }

    public Position getPosition() { return position; }
    public Direction getDirection() { return direction; }
}
