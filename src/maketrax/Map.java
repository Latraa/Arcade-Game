package maketrax;

public class Map {
    private Tile[][] tiles;

    public Map(int rows, int cols) {
        MazeGenerator generator = new MazeGenerator();
        int[][] maze = generator.generate(rows, cols);

        tiles = new Tile[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                tiles[r][c] = new Tile(maze[r][c] == 0);
            }
        }
    }

    public int getRows() {
        return tiles.length;
    }

    public int getCols() {
        return tiles[0].length;
    }

    public Tile getTile(int r, int c) {
        return tiles[r][c];
    }

    public boolean canMove(int r, int c) {
        return r >= 0 && r < getRows()
                && c >= 0 && c < getCols()
                && !tiles[r][c].isWall();
    }

    public void paint(int r, int c) {
        if (canMove(r, c)) {
            tiles[r][c].paint();
        }
    }

    public boolean isComplete() {
        for (int r = 0; r < getRows(); r++) {
            for (int c = 0; c < getCols(); c++) {
                if (!tiles[r][c].isWall()
                        && !tiles[r][c].isPainted()) {
                    return false;
                }
            }
        }

        return true;
    }
}