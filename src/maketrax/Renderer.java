package maketrax;

import javax.swing.JPanel;
import java.awt.*;

public class Renderer extends JPanel {
    private Map map;
    private int size = 30;

    public Renderer(Map m) {
        map = m;
        setPreferredSize(new Dimension(
                map.getCols() * size, map.getRows() * size));
        setBackground(Color.BLACK);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int r = 0; r < map.getRows(); r++) {
            for (int c = 0; c < map.getCols(); c++) {
                Tile tile = map.getTile(r, c);

                if (tile.isWall()) {
                    g.setColor(Color.BLUE);
                } else if (tile.isPainted()) {
                    g.setColor(Color.YELLOW);
                } else {
                    g.setColor(Color.BLACK);
                }

                g.fillRect(c * size, r * size, size, size);
            }
        }
    }
}