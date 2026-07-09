package otus.example.generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SimpleBox box1 = new SimpleBox(10);
        SimpleBox box2 = new SimpleBox(20);
        int sum = (Integer) box1.getObj() + (Integer) box2.getObj();
        System.out.println(sum);
        // 100 строк кода
        box2.setObj("java");
        // 100 строк кода
        if (box1.getObj() instanceof Integer &&
                box2.getObj() instanceof Integer) {
            sum = (Integer) box1.getObj() + (Integer) box2.getObj();
            System.out.println(sum);
        } else {
            System.out.println("error");
        }

        List<String> list = new ArrayList<>();
        list.add("stroka");
        String valList = list.get(0); // проблема взятия данных с кастом решена
        list.add("1L"); // проблема слежение + инстансирования решена

        GenBox<Integer> integerGenBox = new GenBox(10);
        GenBox<Integer> integerGenBox2 = new GenBox(20);
        int genericSum = integerGenBox2.getObj() + integerGenBox.getObj();
//        integerGenBox2.setObj("java");
        GenBox<String> integerGenBox3 = new GenBox("java");

        BoxWithNumber<Integer> boxWithInt1 = new BoxWithNumber<>(1,2,3,4,5);
        BoxWithNumber<Float> boxWithFloat = new BoxWithNumber<>(1.0f,2.0f,3.0f,4.0f,5.0f);
        System.out.println(boxWithInt1.average());
        System.out.println(boxWithFloat.average());
        System.out.println(boxWithInt1.compareAverage(boxWithFloat));

//        float a = 0.7f; // сравнение дробных через равно
//        float b = 0.0f;
//        for (int i = 0; i < 70; i++) {
//            b+=0.01f;
//        }
//        System.out.println(a==b);
//        System.out.println(a);
//        System.out.println(b);
        List<? extends Number> qwe = new ArrayList<>();

    }

}
