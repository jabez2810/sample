public class MoveCommand implements Command {
    private final Rover rover;
    public MoveCommand(Rover rover) { this.rover = rover; }
    public void execute() throws InvalidPositionException, ObstacleDetectedException { rover.move(); }
}