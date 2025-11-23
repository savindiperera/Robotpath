public class Grid {
    private int rows;
    private int cols;
    private int[][] cells;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        cells = new int[rows][cols];
    }

    public void setObstacle(int row, int col) {
        cells[row][col] = 1;
    }

    public boolean isObstacle(int row, int col) {
        return cells[row][col] == 1;
    }

    public boolean isValidCell(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols && !isObstacle(row, col);
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    //printing the grid
    public void printGrid(RobotState robot, RobotState goal) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == robot.getRow() && j == robot.getCol()) {
                    System.out.print("R ");
                } else if (i == goal.getRow() && j == goal.getCol()) {
                    System.out.print("G ");
                } else if (cells[i][j] == 1) {
                    System.out.print("X ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}
