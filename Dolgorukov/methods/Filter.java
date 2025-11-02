package ru.Dolgorukov.methods;

import java.util.ArrayList;
import java.util.List;

public class Filter {
    public static <T> List<T> filter(List<T> list, Test<T> test) {
        List<T> result = new ArrayList<>();
        for (T object : list) {
            if (test.Check(object)) {
                result.add(object);
            }
        }
        return result;
    }
}
