package Api_Project;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Set;

public class MazeImage {
    private final BufferedImage image;
    private final Graphics2D graphics;
    private final int cellSize;

    public MazeImage(int width, int height, int cellSize, Set<Point> white) {
        this.cellSize = cellSize;
        this.image = new BufferedImage(width * cellSize, height * cellSize, BufferedImage.TYPE_INT_RGB);
        this.graphics = image.createGraphics();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Point p = new Point(x, y);
                if (white.contains(p)) {
                    graphics.setColor(Color.WHITE);
                } else {
                    graphics.setColor(Color.BLACK);
                }
                graphics.fillRect(x * cellSize, y * cellSize, cellSize, cellSize);
            }
        }
    }

    public void drawPath(Set<Point> path) {
        graphics.setColor(Color.GREEN);
        for (Point p : path) {
            graphics.fillRect(p.x * cellSize, p.y * cellSize, cellSize, cellSize);
        }
    }

    public BufferedImage getImage() {
        return image;
    }
}
