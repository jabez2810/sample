public class East implements Direction {
    public Direction turnLeft() { return new North(); }
    public Direction turnRight() { return new South(); }
    public Position moveForward(Position current) { return new Position(current.getX() + 1, current.getY()); }
    public String getName() { return "E"; }
}