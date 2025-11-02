package ru.Dolgorukov.methods;

import java.util.List;

public interface Translation<R,T> {
    public R Translate(T object);
}

class Translation1 implements Translation<String, List<String>>{
    public String Translate(List<String> object){
        String str = "";
        for (int i = 0; i < object.size(); i++){
            str += object.get(i);
        }
        return str;
    }
}

class Translation2 implements Translation<Integer, List<Integer>>{
    public Integer Translate(List<Integer> object){
        int sum = 0;
        for (int i = 0; i < object.size(); i++){
            sum += object.get(i);
        }
        return sum;
    }
}

class Translation3 implements Translation<Integer, List<int[]>>{
    public Integer Translate(List<int[]> object){
        int sum = 0;
        for (int i = 0; i < object.size(); i++){
            for (int j = 0; j < object.get(i).length; j++){
                sum += 1;
            }
        }
        return sum;
    }
}