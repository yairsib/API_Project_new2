package Api_Project;

import javax.swing.*;
import java.awt.*;
import java.util.Set;

public class MazeFrame extends JFrame {
    private final MazeImage mazeImage;
    private final Set<Point> whitePoints;

    public MazeFrame(MazeImage mazeImage, Set<Point> whitePoints) {
        this.mazeImage = mazeImage;
        this.whitePoints = whitePoints;

        setTitle("Maze Viewer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        MazePanel panel = new MazePanel(mazeImage);
        add(panel, BorderLayout.CENTER);

        JButton button = new JButton("Check Solution");
        button.addActionListener(e -> {
            Set<Point> path = DFSPathFinder.findPath(new Point(0, 0), new Point(29, 29), whitePoints);
            if (!path.isEmpty()) {
                mazeImage.drawPath(path);
                panel.repaint(); // מרענן את הציור
            } else {
                JOptionPane.showMessageDialog(this, "❌ לא נמצא פתרון.");
            }
        });

        add(button, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
