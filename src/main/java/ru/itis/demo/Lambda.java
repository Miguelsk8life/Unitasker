package ru.itis.demo;

@FunctionalInterface
interface MiOperacion {
    int operacion(int a, int b);
}

public class Lambda {
    public static void main(String[] args) {
        MiOperacion suma = (a, b) -> a + b;
        int result = suma.operacion(5, 3);
        System.out.println(result); // Output: 8
    }
}