package ru.Dolgorukov.box;

public class Box<T> {
    private T object;

    public Box(T object){
        this.object = object;
    }

    public Box(){
        this.object = null;
    }

    public T getObject(){
        return object;
    }

    public T getObjectDelete() {
        T object1 = object;
        object = null;
        return object1;
    }

    public void setObject(T object) {
        if (this.object != null){
            throw new IllegalStateException("Коробка занята");
        } else {
            this.object = object;
        }
    }

    public boolean isFilledIn(){
        if (this.object != null){
            return true;
        } else {
            return false;
        }
    }

    public double maxValue(Box<? extends Number>... boxes) {
        if (boxes.length == 0) {
            throw new IllegalStateException("Не были переданы коробки");
        }
        boolean oneNotNull = false;
        double max = Double.NEGATIVE_INFINITY;
        double value;
        for (Box<? extends Number> box : boxes) {
            if (box.getObject() != null) {
                Number number = box.getObject();
                value = number.doubleValue();
                if (value > max) {
                    max = value;
                }
                oneNotNull = true;
            }
        }
        if (oneNotNull == false){
            throw new IllegalStateException("Все коробки пустые");
        }
        return max;
    }
}
