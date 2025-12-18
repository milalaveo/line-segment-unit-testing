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

    @Test
    void endpointOnLine_shouldReturnTrue_whenPointLiesOnLine() {
        // Arrange
        int x = 1;
        int y = 1;

        // Act
        boolean result = LineRelationService.endpointOnLine(x, y);

        // Assert
        assertTrue(result);
    }

    @Test
    void endpointOnLine_shouldReturnFalse_whenPointDoesNotLieOnLine() {
        // Arrange
        int x = 0;
        int y = 0;

        // Act
        boolean result = LineRelationService.endpointOnLine(x, y);

        // Assert
        assertFalse(result);
    }

    @ParameterizedTest
    @CsvSource({
        "1,1, 6,4, LIES_ON_LINE",     // both endpoints lie on the line
        "1,1, 0,0, INTERSECTS",       // one endpoint lies on the line
        "0,0, 5,5, INTERSECTS",       // endpoints are on different sides
        "0,1, 2,3, NO_INTERSECTION"  // both endpoints are on the same side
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
    void lineValue_shouldReturnCorrectResult_forVariousPoints() {
        // Act & Assert

        // Point lies on the line
        assertEquals(0, LineRelationService.lineValue(1, 1));

        // Point does not lie on the line
        assertEquals(-2, LineRelationService.lineValue(0, 0));

        // Point with negative x-coordinate
        assertEquals(4, LineRelationService.lineValue(-2, 0));
    }
}
