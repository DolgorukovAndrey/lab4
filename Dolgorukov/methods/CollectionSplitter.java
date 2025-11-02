package ru.Dolgorukov.methods;

import java.util.*;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

public class CollectionSplitter {
    public static <T, P extends Collection<? super T>, K> java.util.Map<K, P> collection(
            Collection<T> list,
            Supplier<P> supplier,
            Function<T, K> distribution
    ) {
        Map<K, P> result = new HashMap<>();
        for (T item : list) {
            K key = distribution.apply(item);
            if (!result.containsKey(key)) {
                result.put(key, supplier.get());
            }
            result.get(key).add(item);
        }
        return result;
    }
}