package Api_Project;

import java.awt.*;
import java.util.*;

public class DFSPathFinder {
    public static Set<Point> findPath(Point start, Point end, Set<Point> allowed) {
        Stack<Point> stack = new Stack<>();
        Map<Point, Point> parent = new HashMap<>();
        Set<Point> visited = new HashSet<>();
        stack.push(start);
        visited.add(start);

        int[][] directions = {{0,1}, {1,0}, {0,-1}, {-1,0}};

        while (!stack.isEmpty()) {
            Point current = stack.pop();
            if (current.equals(end)) {
                Set<Point> path = new HashSet<>();
                Point p = end;
                while (p != null) {
                    path.add(p);
                    p = parent.get(p);
                }
                return path;
            }

            for (int[] dir : directions) {
                Point neighbor = new Point(current.x + dir[0], current.y + dir[1]);
                if (allowed.contains(neighbor) && !visited.contains(neighbor)) {
                    stack.push(neighbor);
                    visited.add(neighbor);
                    parent.put(neighbor, current);
                }
            }
        }
        return Collections.emptySet();
    }
}
