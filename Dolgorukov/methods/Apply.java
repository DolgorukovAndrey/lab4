package ru.Dolgorukov.methods;

public interface Apply<T> {
    public int Transformation(T object);
}

class Apply1 implements Apply<String>{
    @Override
    public int Transformation(String object) {
        return object.length();
    }
}

class Apply2 implements Apply<Integer>{
    @Override
    public int Transformation(Integer object) {
        return Math.abs(object);
    }
}

class Apply3 implements Apply<int[]>{
    @Override
    public int Transformation(int[] object) {
        int max = object[0];
        for (int i = 1; i < object.length; i++){
            if (object[i] > max){
                max = object[i];
            }
        }
        return max;
    }
}


