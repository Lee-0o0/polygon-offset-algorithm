package com.lee.entity;

import org.junit.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PointTest {

    @Test
    public void equalsUsesQuantizedCoordinates() {
        Point a = new Point(1.0, 2.0);
        Point b = new Point(1.0000004, 2.0000004);
        assertTrue(a.equals(b));
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void hashSetCollapsesEqualPoints() {
        Set<Point> set = new HashSet<>();
        set.add(new Point(10, 20));
        set.add(new Point(10.0000004, 20.0000004));
        assertEquals(1, set.size());
    }

    @Test
    public void distinctPointsNotEqual() {
        Point a = new Point(0, 0);
        Point b = new Point(0, 0.000002);
        assertFalse(a.equals(b));
    }
}