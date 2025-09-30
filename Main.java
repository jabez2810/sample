import java.util.*;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) throws InvalidPositionException {
        // Logger setup
        Logger rootLogger = Logger.getLogger("");
        rootLogger.setLevel(Level.INFO);
        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.INFO);
        rootLogger.addHandler(handler);

        // Initialize Grid and Obstacles
        Set<Position> obstacles = new HashSet<>();
        obstacles.add(new Position(2,2));
        obstacles.add(new Position(3,5));
        Grid grid = new Grid(10, 10, obstacles);

        // Initialize Rover
        Rover rover = new Rover(new Position(0,0), new North(), grid);

        // Create Commands
        List<Command> commands = Arrays.asList(
            new MoveCommand(rover),
            new MoveCommand(rover),
            new TurnRightCommand(rover),
            new MoveCommand(rover),
            new TurnLeftCommand(rover),
            new MoveCommand(rover)
        );

        // Execute Commands
        for(Command cmd : commands) rover.execute(cmd);

        // Status Report
        System.out.println(rover.getStatusReport());
    }
}
