package edu.task4;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link LineRelationService}.
 * 
 * These tests verify the correctness of geometric computations
 * related to a fixed straight line defined by the equation:
 * -3x + 5y - 2 = 0
 */
class LineRelationServiceTest {

    @ParameterizedTest
    @CsvSource({
        "1,1, true",
        "6,4, true",
        "0,0, false",
        "4,3, false",
        "3,2, false"
    })
    void endpointOnLine_shouldReturnExpectedResult_forBoundaryPoints(
            int x, int y, boolean expected) {

        // Act
        boolean result = LineRelationService.endpointOnLine(x, y);

        // Assert
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
        "1,1, 6,4, LIES_ON_LINE",     // both endpoints lie on the line
        "1,1, 0,0, INTERSECTS",       // one endpoint lies on the line
        "0,0, 5,5, INTERSECTS",       // endpoints are on different sides
        "0,1, 2,3, NO_INTERSECTION",  // both endpoints are on the same side
        "1,1, 4,3, INTERSECTS",       // boundary touch (0 and +1)
        "4,3, 3,2, INTERSECTS",       // boundary cross (+1 and -1)
        "4,3, 9,6, NO_INTERSECTION"   // boundary same side (+1 and +1)
    })
    void segmentRelation_shouldReturnExpectedRelation_forGivenEndpoints(
            int x1, int y1,
            int x2, int y2,
            SegmentRelation expected) {

        // Act
        SegmentRelation actual =
                LineRelationService.segmentRelation(x1, y1, x2, y2);

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    void isPerpendicular_shouldReturnTrue_whenSegmentIsPerpendicularToLine() {
        // Arrange
        int x1 = 0;
        int y1 = 0;
        int x2 = 3;
        int y2 = -5;

        // Act
        boolean result =
                LineRelationService.isPerpendicular(x1, y1, x2, y2);

        // Assert
        assertTrue(result);
    }

    @Test
    void isPerpendicular_shouldReturnFalse_whenSegmentIsNotPerpendicularToLine() {
        // Arrange
        int x1 = 0;
        int y1 = 0;
        int x2 = 1;
        int y2 = 1;

        // Act
        boolean result =
                LineRelationService.isPerpendicular(x1, y1, x2, y2);

        // Assert
        assertFalse(result);
    }

    @Test
    void isPerpendicular_shouldReturnTrue_forNegativeDirectionVector() {
        // Arrange
        int x1 = 1;
        int y1 = 1;
        int x2 = -2;
        int y2 = 6;

        // Act
        boolean result =
                LineRelationService.isPerpendicular(x1, y1, x2, y2);

        // Assert
        assertTrue(result);
    }

    @Test
    void perpendicularSegment_shouldIntersectLine_whenEndpointOnLine() {
        // Arrange
        int x1 = 6;
        int y1 = 4;
        int x2 = 3;
        int y2 = 9;

        // Act
        SegmentRelation relation =
                LineRelationService.segmentRelation(x1, y1, x2, y2);
        boolean perpendicular =
                LineRelationService.isPerpendicular(x1, y1, x2, y2);

        // Assert
        assertEquals(SegmentRelation.INTERSECTS, relation);
        assertTrue(perpendicular);
    }

    @Test
    void lineValue_shouldReturnCorrectResult_forVariousPoints() {
        // Act & Assert

        // Point lies on the line
        assertEquals(0, LineRelationService.lineValue(1, 1));

        // Point does not lie on the line
        assertEquals(-2, LineRelationService.lineValue(0, 0));

        // Point with negative x-coordinate
        assertEquals(4, LineRelationService.lineValue(-2, 0));

        // Boundary values near the line
        assertEquals(1, LineRelationService.lineValue(4, 3));
        assertEquals(-1, LineRelationService.lineValue(3, 2));
    }
}
