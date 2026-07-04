package edu.bfu.javacourse.hw00basics;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExpressionTasksTest {
    @Test
    void expressionTasksProduceExpectedNumericResults() {
        assertEquals(27.920827186959386, ExpressionTasks.task01(), 1.0e-12);
        assertEquals(23.614487239975006, ExpressionTasks.task02(), 1.0e-12);
        assertEquals(-0.08507354456675305, ExpressionTasks.task03(), 1.0e-12);
        assertEquals(0.0003496618511117351, ExpressionTasks.task04(), 1.0e-12);
        assertEquals(0.16666666666666669, ExpressionTasks.task05(), 1.0e-12);
    }

    @Test
    void booleanExpressionTasksProduceExpectedResults() {
        assertFalse(ExpressionTasks.task06());
        assertFalse(ExpressionTasks.task07());
        assertTrue(ExpressionTasks.task08());
        assertFalse(ExpressionTasks.task09());
    }

    @Test
    void squareComparisonHelperCoversBothBooleanOutcomes() {
        assertTrue(ExpressionTasks.haveEqualSquares(2, -2));
        assertFalse(ExpressionTasks.haveEqualSquares(6, -1));
    }
}
