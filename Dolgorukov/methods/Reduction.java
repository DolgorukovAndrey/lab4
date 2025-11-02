package ru.Dolgorukov.methods;

import java.util.List;

public class Reduction {
    public static <T, R> R reduction(List<T> list, Translation<R, List<T>> translator) {
        return translator.Translate(list);
    }
}
