package maketrax;

public class Tile {
    private boolean wall;
    private boolean painted;

    public Tile(boolean wall) {
        this.wall = wall;
        painted = false;
    }

    public boolean isWall() {
        return wall;
    }

    public boolean isPainted() {
        return painted;
    }

    public void paint() {
        if (!wall) {
            painted = true;
        }
    }

    public void unpaint() {
        painted = false;
    }
}