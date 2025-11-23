import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Working Directory: " + System.getProperty("user.dir"));

            BufferedReader br = new BufferedReader(
                    new FileReader("C:\\Users\\Hp\\IdeaProjects\\Tutorial13\\Robotpath\\src\\grid_input.txt")
            );

            String[] line = br.readLine().trim().split("\\s+");
            int rows = Integer.parseInt(line[0]);
            int cols = Integer.parseInt(line[1]);
            Grid grid = new Grid(rows, cols);

            line = br.readLine().trim().split("\\s+");
            int startRow = Integer.parseInt(line[0]);
            int startCol = Integer.parseInt(line[1]);
            RobotState start = new RobotState(startRow, startCol, "N");

            line = br.readLine().trim().split("\\s+");
            int goalRow = Integer.parseInt(line[0]);
            int goalCol = Integer.parseInt(line[1]);
            RobotState goal = new RobotState(goalRow, goalCol, "N");

            int numObstacles = Integer.parseInt(br.readLine().trim());
            for (int i = 0; i < numObstacles; i++) {
                line = br.readLine().trim().split("\\s+");
                int obsRow = Integer.parseInt(line[0]);
                int obsCol = Integer.parseInt(line[1]);
                grid.setObstacle(obsRow, obsCol);
            }

            br.close();

            System.out.println("\nInitial Grid:");
            grid.printGrid(start, goal);

            PathPlanner planner = new PathPlanner(grid, start, goal);
            planner.findPath();

        } catch (IOException e) {
            System.out.println("Error reading input file: " + e.getMessage());
        }
    }
}
