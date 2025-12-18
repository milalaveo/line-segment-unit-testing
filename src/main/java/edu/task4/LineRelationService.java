package edu.task4;

/**
 * Utility class that provides methods for analyzing the relative position
 * of a line segment with respect to a fixed straight line.
 *
 * The straight line is defined by the equation:
 *     -3x + 5y - 2 = 0
 */
public class LineRelationService {

    /**
     * Evaluates the left-hand side of the line equation for a given point.
     *
     * The sign of the returned value indicates the position of the point:
     *  - zero     ->the point lies exactly on the line
     *  - positive ->the point is on one side of the line
     *  - negative ->the point is on the opposite side of the line
     *
     * @param x x-coordinate of the point
     * @param y y-coordinate of the point
     * @return value of the line equation at the given point
     */
    public static int lineValue(int x, int y) {
        return -3 * x + 5 * y - 2;
    }

    /**
     * Determines the relative position of a line segment with respect
     * to the given straight line.
     *
     * The relation is determined based on the signs of the line equation
     * evaluated at both endpoints of the segment:
     *  - both values are zero        -> the segment lies on the line
     *  - one value is zero           -> the segment intersects the line
     *  - values have opposite signs  -> the segment intersects the line
     *  - values have the same sign   -> the segment does not intersect the line
     *
     * @param x1 x-coordinate of the first endpoint
     * @param y1 y-coordinate of the first endpoint
     * @param x2 x-coordinate of the second endpoint
     * @param y2 y-coordinate of the second endpoint
     * @return relative position of the segment with respect to the line
     */
    public static SegmentRelation segmentRelation(int x1, int y1, int x2, int y2) {
        int v1 = lineValue(x1, y1);
        int v2 = lineValue(x2, y2);

        // Both endpoints lie on the line
        if (v1 == 0 && v2 == 0) {
            return SegmentRelation.LIES_ON_LINE;
        }

        // One endpoint lies on the line or endpoints are on opposite sides
        if (v1 == 0 || v2 == 0 || v1 * v2 < 0) {
            return SegmentRelation.INTERSECTS;
        }

        // Both endpoints are on the same side of the line
        return SegmentRelation.NO_INTERSECTION;
    }

    /**
     * Checks whether the line segment is perpendicular to the given straight line.
     *
     * The straight line has a normal vector (-3, 5), therefore a direction vector
     * of the line can be chosen as (5, 3).
     *
     * Two vectors are perpendicular if their dot product is equal to zero.
     *
     * @param x1 x-coordinate of the first endpoint of the segment
     * @param y1 y-coordinate of the first endpoint of the segment
     * @param x2 x-coordinate of the second endpoint of the segment
     * @param y2 y-coordinate of the second endpoint of the segment
     * @return true if the segment is perpendicular to the line, false otherwise
     */
    public static boolean isPerpendicular(int x1, int y1, int x2, int y2) {
        int dx = x2 - x1;
        int dy = y2 - y1;

        // Direction vector of the line is (5, 3)
        return (5 * dx + 3 * dy) == 0;
    }

    /**
     * Checks whether a given endpoint of a segment lies on the straight line.
     *
     * @param x x-coordinate of the endpoint
     * @param y y-coordinate of the endpoint
     * @return true if the endpoint lies on the line, false otherwise
     */
    public static boolean endpointOnLine(int x, int y) {
        return lineValue(x, y) == 0;
    }
}
