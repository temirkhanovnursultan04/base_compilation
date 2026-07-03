package lesson_1_java_compilation;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        System.out.println(a + b);

        List list = new ArrayList();
        Human h = new Human();
        h.name = "John";
        System.out.println(h.name);
    }
}

class Human {
    String name;
}

