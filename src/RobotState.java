public class RobotState {
    private int row;
    private int col;
    private String orientation;

    public RobotState(int row, int col, String orientation) {
        this.row = row;
        this.col = col;
        this.orientation = orientation;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public String getOrientation() {
        return orientation;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public void setOrientation(String orientation) {
        this.orientation = orientation;
    }
}
