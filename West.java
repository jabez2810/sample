public class West implements Direction {
    public Direction turnLeft() { return new South(); }
    public Direction turnRight() { return new North(); }
    public Position moveForward(Position current) { return new Position(current.getX() - 1, current.getY()); }
    public String getName() { return "W"; }
}