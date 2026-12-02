package com.lee.test;

import com.lee.algorithm.OffsetAlgorithm;
import com.lee.display.MainWindow;
import com.lee.entity.Point;
import com.lee.util.FileUtil;
import org.junit.Ignore;
import org.junit.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Ignore("Swing 可视化演示，在 IDE 中单独运行本类")
public class OffsetTest {

    @Test
    public void testTriangle() throws IOException {
        offsetTest("/file/triangle.txt", 3.0, 10);
    }

    @Test
    public void testRectangle() throws IOException {
        offsetTest("/file/rectangle.txt", 3.0, 20);
    }

    @Test
    public void testStar() throws IOException {
        offsetTest("/file/star.txt", 4.0, 17);
    }

    @Test
    public void testTunnel() throws IOException {
        offsetTest("/file/tunnel.txt", 2.0, 30);
    }

    @Test
    public void test5Edge() throws IOException {
        offsetTest("/file/5edge.txt", 5.0, 5);
    }

    public void offsetTest(String classpathFile, double distance, int layers) throws IOException {
        List<Point> points = FileUtil.readPointsFromClasspath(classpathFile);
        List<List<Point>> contours = new ArrayList<>();
        contours.add(points);
        // 逐层获取内缩轮廓
        for(int i = 1; i <= layers ; i++) {
            List<List<Point>> lists = OffsetAlgorithm.offsetAlgorithm(points, i * distance);
            if (lists!=null){
                contours.addAll(lists);
            }
        }
        // 显示结果
        MainWindow mainWindow = new MainWindow(contours);
        mainWindow.show();

        try {
            TimeUnit.HOURS.sleep(1);
        }catch (Exception e){}
    }
}
