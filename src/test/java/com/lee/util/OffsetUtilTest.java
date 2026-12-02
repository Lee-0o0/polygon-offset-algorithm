package com.lee.util;

import com.lee.entity.LineSegment;
import com.lee.entity.Point;
import org.junit.Test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class OffsetUtilTest {

    @Test
    public void intersectionOfCrossingSegments() {
        LineSegment horizontal = new LineSegment(new Point(0, 5), new Point(10, 5));
        LineSegment vertical = new LineSegment(new Point(5, 0), new Point(5, 10));
        Point hit = OffsetUtil.intersection(horizontal, vertical);
        assertNotNull(hit);
        assertTrue(new Point(5, 5).equals(hit));
    }

    @Test
    public void parallelSegmentsNoIntersection() {
        LineSegment a = new LineSegment(new Point(0, 0), new Point(1, 0));
        LineSegment b = new LineSegment(new Point(0, 1), new Point(1, 1));
        assertNull(OffsetUtil.intersection(a, b));
    }
}