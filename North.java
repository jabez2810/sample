public class North implements Direction {
    public Direction turnLeft() { return new West(); }
    public Direction turnRight() { return new East(); }
    public Position moveForward(Position current) { return new Position(current.getX(), current.getY() + 1); }
    public String getName() { return "N"; }
}