public interface Direction {
    Direction turnLeft();
    Direction turnRight();
    Position moveForward(Position current);
    String getName();
}
