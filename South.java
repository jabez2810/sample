public class South implements Direction {
    public Direction turnLeft() { return new East(); }
    public Direction turnRight() { return new West(); }
    public Position moveForward(Position current) { return new Position(current.getX(), current.getY() - 1); }
    public String getName() { return "S"; }
}
