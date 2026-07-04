package edu.bfu.javacourse.hw05arraylist.task01;

import edu.bfu.javacourse.hw05arraylist.ValidationException;
import java.util.ArrayList;
import java.util.List;

public final class PivotListSplitter {

    public PivotSplitResult splitAroundFirstPivot(List<Integer> values, int pivot) {
        int pivotIndex = values.indexOf(pivot);
        if (pivotIndex < 0) {
            throw new ValidationException(
                "Pivot value '" + pivot + "' was not found in the list. Provide a pivot that exists in the input list."
            );
        }

        ArrayList<Integer> before = new ArrayList<>(values.subList(0, pivotIndex));
        ArrayList<Integer> after = new ArrayList<>(values.subList(pivotIndex + 1, values.size()));
        return new PivotSplitResult(before, after);
    }
}
