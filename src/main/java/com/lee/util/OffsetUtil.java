package com.lee.util;

import com.lee.entity.LineSegment;
import com.lee.entity.Point;

/**
 * 线段交点计算（无状态工具类）
 */
public final class OffsetUtil {

    private OffsetUtil() {}

    public static Point intersection(LineSegment lineSegment1, LineSegment lineSegment2) {
        Point first = lineSegment1.getStartPoint();
        Point second = lineSegment1.getEndPoint();
        Point first1 = lineSegment2.getStartPoint();
        Point second1 = lineSegment2.getEndPoint();

        double[] start1 = new double[] {first.getX(), first.getY()};
        double[] end1 = new double[] {second.getX(), second.getY()};
        double[] start2 = new double[] {first1.getX(), first1.getY()};
        double[] end2 = new double[] {second1.getX(), second1.getY()};

        double[] hit = intersection(start1, end1, start2, end2);
        if (hit.length == 0) {
            return null;
        }
        return new Point(hit[0], hit[1]);
    }

    public static double[] intersection(
            double[] start1, double[] end1, double[] start2, double[] end2) {
        double x1 = start1[0], y1 = start1[1];
        double x2 = end1[0], y2 = end1[1];
        double x3 = start2[0], y3 = start2[1];
        double x4 = end2[0], y4 = end2[1];

        if ((y4 - y3) * (x2 - x1) == (y2 - y1) * (x4 - x3)) {
            if ((y2 - y1) * (x3 - x1) == (y3 - y1) * (x2 - x1)) {
                double[] best = new double[0];
                if (inside(x1, y1, x2, y2, x3, y3)) {
                    best = preferIntersection(best, x3, y3);
                }
                if (inside(x1, y1, x2, y2, x4, y4)) {
                    best = preferIntersection(best, x4, y4);
                }
                if (inside(x3, y3, x4, y4, x1, y1)) {
                    best = preferIntersection(best, x1, y1);
                }
                if (inside(x3, y3, x4, y4, x2, y2)) {
                    best = preferIntersection(best, x2, y2);
                }
                return best;
            }
            return new double[0];
        }

        double t1 =
                (x3 * (y4 - y3) + y1 * (x4 - x3) - y3 * (x4 - x3) - x1 * (y4 - y3))
                        / ((x2 - x1) * (y4 - y3) - (x4 - x3) * (y2 - y1));
        double t2 =
                (x1 * (y2 - y1) + y3 * (x2 - x1) - y1 * (x2 - x1) - x3 * (y2 - y1))
                        / ((x4 - x3) * (y2 - y1) - (x2 - x1) * (y4 - y3));
        if (t1 >= 0.0 && t1 <= 1.0 && t2 >= 0.0 && t2 <= 1.0) {
            return new double[] {x1 + t1 * (x2 - x1), y1 + t1 * (y2 - y1)};
        }
        return new double[0];
    }

    static boolean inside(double x1, double y1, double x2, double y2, double xk, double yk) {
        return (x1 == x2 || (Math.min(x1, x2) <= xk && xk <= Math.max(x1, x2)))
                && (y1 == y2 || (Math.min(y1, y2) <= yk && yk <= Math.max(y1, y2)));
    }

  private static double[] preferIntersection(double[] current, double xk, double yk) {
        if (current.length == 0 || xk < current[0] || (xk == current[0] && yk < current[1])) {
            return new double[] {xk, yk};
        }
        return current;
    }
}