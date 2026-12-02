package com.lee.util;

import com.lee.entity.Point;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {
    /**
     * 从路径file中读取多边形轮廓点
     * @param file
     * @return
     */
    public static List<Point> readPoints(String file) throws IOException {
        try (BufferedReader fileReader = new BufferedReader(new FileReader(file))) {
            return parsePoints(fileReader);
        }
    }

    /**
     * 从 classpath 资源读取多边形轮廓点（如 {@code /file/triangle.txt}）
     */
    public static List<Point> readPointsFromClasspath(String classpathLocation) throws IOException {
        try (InputStream in = FileUtil.class.getResourceAsStream(classpathLocation)) {
            if (in == null) {
                throw new FileNotFoundException("Classpath resource not found: " + classpathLocation);
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                return parsePoints(reader);
            }
        }
    }

    private static List<Point> parsePoints(BufferedReader reader) throws IOException {
        List<Point> polygon = new ArrayList<>();
        String content;
        while ((content = reader.readLine()) != null) {
            String[] strings = content.split(",");
            polygon.add(new Point(Double.parseDouble(strings[0]), Double.parseDouble(strings[1])));
        }
        return polygon;
    }
}
