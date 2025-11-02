package ru.Dolgorukov.methods;

import java.util.*;

import static ru.Dolgorukov.methods.Filter.filter;
import static ru.Dolgorukov.methods.Map.map;
import static ru.Dolgorukov.methods.Reduction.reduction;


public class TestWork {
    public void test1() {
        List<String> strings = new ArrayList<>();
        strings.add("qwerty");
        strings.add("asdfg");
        strings.add("zx");
        List<Integer> lengths = map(strings, new Apply1());
        System.out.println("Длины строк: " + lengths);
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(-3);
        numbers.add(7);
        List<Integer> absoluteValues = map(numbers, new Apply2());
        System.out.println("Значения по модулю: " + absoluteValues);
        List<int[]> arrays = new ArrayList<>();
        arrays.add(new int[]{11, 2, 23, -124});
        arrays.add(new int[]{-1, 5, 77, 65});
        arrays.add(new int[]{2, 0, 2, -29});
        List<Integer> maxValues = map(arrays, new Apply3());
        System.out.println("Максимальные значения: " + maxValues);
    }

    public void test2() {
        List<String> strings = new ArrayList<>();
        strings.add("qwerty");
        strings.add("asdfg");
        strings.add("zx");
        List<String> lengths = filter(strings, new Test1());
        System.out.println("Отфильтрованный массив (длина строки <= 3): " + lengths);
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(-3);
        numbers.add(7);
        List<Integer> absoluteValues = filter(numbers, new Test2());
        System.out.println("Отфильтрованный массив (положительный эелементы): " + absoluteValues);
        List<int[]> arrays = new ArrayList<>();
        arrays.add(new int[]{11, 2, 23, -124});
        arrays.add(new int[]{-1, 5, 77, 65});
        arrays.add(new int[]{2, 0, 2, -29});
        arrays.add(new int[]{-2, -1, -29});
        List<int[]> arraysInt = filter(arrays, new Test3());
        System.out.println("Массивы без положительных элементов:");
        for (int i = 0; i < arraysInt.size(); i++) {
            System.out.print("{ ");
            for (int j = 0; j < arraysInt.get(i).length; j++) {
                System.out.print(arraysInt.get(i)[j] + " ");
            }
            System.out.println("}");
        }
    }

    public void test3() {
        List<String> strings = new ArrayList<>();
        List<String> strings1 = new ArrayList<>();
        strings.add("qwerty");
        strings.add("asdfg");
        strings.add("zx");
        System.out.println("Все строки в одной: " + reduction(strings, new Translation1()));
        System.out.println("Все строки в одной: " + reduction(strings1, new Translation1()));
        List<Integer> numbers = new ArrayList<>();
        List<Integer> numbers1 = new ArrayList<>();
        numbers.add(1);
        numbers.add(-3);
        numbers.add(7);
        System.out.println("Сумма всех чисел: " + reduction(numbers, new Translation2()));
        System.out.println("Сумма всех чисел: " + reduction(numbers1, new Translation2()));
        List<int[]> arrays = new ArrayList<>();
        List<int[]> arrays1 = new ArrayList<>();
        arrays.add(new int[]{11, 2, 23, -124});
        arrays.add(new int[]{-1, 5, 77, 65});
        arrays.add(new int[]{2, 0, 2, -29});
        arrays.add(new int[]{-2, -1, -29});
        System.out.println("Кол-во элементов: " + reduction(arrays, new Translation3()));
        System.out.println("Кол-во элементов: " + reduction(arrays1, new Translation3()));
    }

    public void test4(){
        Method methods = new Method();
        List<Integer> numbers = Arrays.asList(1, -3, 7);
        java.util.Map<Boolean, List<Integer>> grouped = CollectionSplitter.collection(
                numbers,
                ArrayList::new,
                Method::isPositive
        );
        System.out.println("Положительные числа: " + grouped.get(true));
        System.out.println("Отрицательные числа: " + grouped.get(false));

        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx", "qw");
        java.util.Map<Integer, List<String>> groupedSize = CollectionSplitter.collection(
                strings,
                ArrayList::new,
                String::length
        );
        for (java.util.Map.Entry<Integer, List<String>> entry : groupedSize.entrySet()) {
            System.out.println("Строки длиной " + entry.getKey() + ": " + entry.getValue());
        }

        List<String> strings2 = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
        java.util.Map<String, List<String>> unique = CollectionSplitter.collection(
                strings2,
                ArrayList::new,
                s -> s
        );
        Set<String> uniqueStr = unique.keySet();
        System.out.println("Уникальные строки: " + uniqueStr);
    }
}

