package ru.Dolgorukov.methods;

public interface Test<T> {
    public boolean Check(T object);
}

class Test1 implements Test<String>{
    public boolean Check(String object){
        return object.length() <= 3 ;
    }
}

class Test2 implements Test<Integer>{
    public boolean Check(Integer object){
        return object >= 0;
    }
}

class Test3 implements Test<int[]>{
    public boolean Check(int[] object){
        boolean flag = true;
        for (int i = 0; i < object.length; i++){
            if (object[i] > 0){
                flag = false;
                break;
            }
        }
        return flag;
    }
}
