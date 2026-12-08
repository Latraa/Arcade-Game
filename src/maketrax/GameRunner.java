package maketrax;

import javax.swing.JFrame;

public class GameRunner extends JFrame
{
    private static final int WIDTH = 1000;
    private static final int HEIGHT = 800;

    public GameRunner()
    {
        super("Make Trax");

        setSize(WIDTH, HEIGHT);

        Map map = new Map(21, 21);


        getContentPane().add(new Renderer(map));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setVisible(true);
    }

    public static void main(String args[])
    {
        GameRunner run = new GameRunner();
    }
}