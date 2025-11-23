public class PathPlanner {
    private Grid grid;
    private RobotState start;
    private RobotState goal;

    private int[][] directions = { {-1,0}, {1,0}, {0,-1}, {0,1} };

    public PathPlanner(Grid grid, RobotState start, RobotState goal) {
        this.grid = grid;
        this.start = start;
        this.goal = goal;
    }

    //finding the path
    public void findPath() {
        boolean[][] visited = new boolean[grid.getRows()][grid.getCols()];
        RobotState[][] parent = new RobotState[grid.getRows()][grid.getCols()];

        CustomQueue queue = new CustomQueue(grid.getRows() * grid.getCols());
        queue.enqueue(start);
        visited[start.getRow()][start.getCol()] = true;

        boolean found = false;

        while (!queue.isEmpty()) {
            RobotState current = queue.dequeue();

            if (current.getRow() == goal.getRow() && current.getCol() == goal.getCol()) {
                found = true;
                break;
            }

            for (int[] dir : directions) {
                int newRow = current.getRow() + dir[0];
                int newCol = current.getCol() + dir[1];

                if (grid.isValidCell(newRow, newCol) && !visited[newRow][newCol]) {
                    visited[newRow][newCol] = true;
                    parent[newRow][newCol] = current;
                    queue.enqueue(new RobotState(newRow, newCol, ""));
                }
            }
        }

        if (found) {
            System.out.println("\n Path found!");
            printPath(parent);
        } else {
            System.out.println("\n No path found.");
        }

    }

    //printing the path
    private void printPath(RobotState[][] parent) {
        // Internal Stack Implementation (LIFO)
        RobotState[] stack = new RobotState[grid.getRows() * grid.getCols()];
        int top = -1;

        RobotState current = goal;

        // from goal to start and push into stack
        while (current != null) {
            if (top == stack.length - 1) {
                System.out.println("Stack overflow!");
                return;
            }
            stack[++top] = current;
            current = parent[current.getRow()][current.getCol()];
        }

        // Pop from stack to print path from start to goal
        System.out.println("Path from start to goal:");
        while (top >= 0) {
            RobotState step = stack[top--];
            System.out.println("(" + step.getRow() + ", " + step.getCol() + ")");
        }
    }
}
