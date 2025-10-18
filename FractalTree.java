import javax.swing.*;
import java.awt.*;

public class FractalTree extends JPanel {

    private final int MAX_DEPTH = 9;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Start the recursion from the bottom center of the panel
        int startX = getWidth() / 2;
        int startY = getHeight() - 50;
        drawTree(g, startX, startY, -90, MAX_DEPTH);
    }

    /**
     * Recursively draws a fractal tree.
     * @param g The graphics object to draw on.
     * @param x1 The starting x-coordinate of the branch.
     * @param y1 The starting y-coordinate of the branch.
     * @param angle The angle of the branch in degrees.
     * @param depth The current recursion depth.
     */
    private void drawTree(Graphics g, int x1, int y1, double angle, int depth) {
        // 1. Base Case
        if (depth == 0) return;

        // 2. Compute branch length (shorter each level)
        int length = depth * 10;

        // Calculate the end point of the branch using trigonometry
        int x2 = x1 + (int) (Math.cos(Math.toRadians(angle)) * length);
        int y2 = y1 + (int) (Math.sin(Math.toRadians(angle)) * length);

        // Optional: make branches change color by depth (green -> brown)
        g.setColor(new Color(50 + depth * 15, 30 + depth * 10, 0));

        // Draw the current branch
        g.drawLine(x1, y1, x2, y2);

        // 3. Recursive calls for left and right branches
        drawTree(g, x2, y2, angle - 20, depth - 1);  // Left branch
        drawTree(g, x2, y2, angle + 20, depth - 1);  // Right branch
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Recursive Fractal Tree");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 700);
        frame.add(new FractalTree());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
