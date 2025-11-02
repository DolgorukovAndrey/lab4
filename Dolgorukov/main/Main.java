package ru.Dolgorukov.main;
import ru.Dolgorukov.box.Box;
import ru.Dolgorukov.methods.TestWork;
public class Main {
    public static void main(String[] args) {
        TestWork testWork = new TestWork();
        Box box1 = new Box(11);
        Box box2 = new Box(-12);
        Box box3 = new Box(33);
        System.out.println("Попытка положить в заполненную коробку:");
        try {
            box3.setObject(4);
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            double max = box1.maxValue(box1, box2, box3);
            System.out.println("Максимальное значение: " + max);
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println("box1 = " + box1.getObjectDelete());
        System.out.println("box2 = " + box2.getObjectDelete());
        System.out.println("box3 = " + box3.getObjectDelete());
        System.out.println("Передача пустых коробок:");
        try {
            double max = box1.maxValue(box1, box2, box3);
            System.out.println("Максимальное значение: " + max);
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        box1.setObject("string");
        box2.setObject(2.5);
        System.out.println("Другие типы данных в коробке:");
        System.out.println("box1 = " + box1.getObjectDelete());
        System.out.println("box2 = " + box2.getObjectDelete());
        System.out.println("3.1");
        testWork.test1();
        System.out.println("3.2");
        testWork.test2();
        System.out.println("3.3");
        testWork.test3();
        System.out.println("3.4");
        testWork.test4();
    }
}



