package Api_Project;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        int width = 30;
        int height = 30;
        int cellSize = 20;

        Set<Point> whitePoints = fetchWhitePointsFromAPI();

        MazeImage mazeImage = new MazeImage(width, height, cellSize, whitePoints);

        SwingUtilities.invokeLater(() -> new MazeFrame(mazeImage, whitePoints));
    }

    private static Set<Point> fetchWhitePointsFromAPI() {
        Set<Point> white = new HashSet<>();
        try {
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                    .url("https://app.seker.live/fm1/get-points")
                    .build();
            Response response = client.newCall(request).execute();
            String res = response.body().string();

            JSONArray jsonArray = new JSONArray(res);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                white.add(new Point(obj.getInt("x"), obj.getInt("y")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return white;
    }
}
