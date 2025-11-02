package ru.Dolgorukov.methods;

import java.util.ArrayList;
import java.util.List;

public class Map {
    public static <T> List<Integer> map(List<T> list, Apply<T> apply) {
        List<Integer> result = new ArrayList<>();
        for (T object : list) {
            result.add(apply.Transformation(object));
        }
        return result;
    }
}
