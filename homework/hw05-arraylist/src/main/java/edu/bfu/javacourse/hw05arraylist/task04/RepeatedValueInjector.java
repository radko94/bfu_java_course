package edu.bfu.javacourse.hw05arraylist.task04;

import java.util.ArrayList;
import java.util.List;

public final class RepeatedValueInjector {

    public ArrayList<Integer> injectBeforeEach(List<Integer> values, int repeatedValue) {
        ArrayList<Integer> result = new ArrayList<>(values.size() * 2);
        for (Integer value : values) {
            result.add(repeatedValue);
            result.add(value);
        }
        return result;
    }
}
