package com.lee.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * 点坐标在构造与 setter 中统一保留 {@link #COORDINATE_SCALE} 位小数，
 * {@link #equals(Object)} 与 {@link #hashCode()} 基于量化后的坐标，满足集合去重契约。
 */
public class Point implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 与构造/setter 量化精度一致 */
    public static final int COORDINATE_SCALE = 6;

    double x;
    double y;

    public Point(double x, double y) {
        this.x = quantize(x);
        this.y = quantize(y);
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = quantize(x);
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = quantize(y);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Point point = (Point) o;
        return Double.compare(point.x, x) == 0 && Double.compare(point.y, y) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "Point{" + "x=" + x + ", y=" + y + '}';
    }

    static double quantize(double value) {
        return BigDecimal.valueOf(value).setScale(COORDINATE_SCALE, RoundingMode.HALF_UP).doubleValue();
    }
}