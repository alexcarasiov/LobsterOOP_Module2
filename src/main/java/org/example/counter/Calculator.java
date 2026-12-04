package org.example.counter;

public final class Calculator { // final Prevents class inheritance (Verbietet die Vererbung von Klassen)

    private Calculator(){} //closed constructor

    public static double add(double a, double b) {
        return a + b;
    }

    public static double sub(double a, double b) {
        return  a - b;
    }

    public static double mul(double a, double b) {
        return  a * b;
    }

    public static double div(double a, double b) {
        if (b == 0) {
            return 0.0;
        }
        return   a / b;
    }

}
