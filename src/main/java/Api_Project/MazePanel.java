package Api_Project;

import javax.swing.*;
import java.awt.*;

public class MazePanel extends JPanel {
    private final MazeImage mazeImage;

    public MazePanel(MazeImage mazeImage) {
        this.mazeImage = mazeImage;
        int width = mazeImage.getImage().getWidth();
        int height = mazeImage.getImage().getHeight();
        setPreferredSize(new Dimension(width, height));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(mazeImage.getImage(), 0, 0, null);
    }
}
