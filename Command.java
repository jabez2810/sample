public interface Command {
    void execute() throws InvalidPositionException, ObstacleDetectedException;
}
