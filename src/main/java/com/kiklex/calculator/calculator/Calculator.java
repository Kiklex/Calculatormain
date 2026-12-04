package com.kiklex.calculator.calculator;

public class Calculator {

    public static int calculate(int g, int h, String operator) {
        if (operator.equals("+")) {
            return g + h;
        } else if (operator.equals("-")) {
            return g - h;
        } else if (operator.equals("*")) {
            return g * h;
        } else if (operator.equals("/")) {
            if (h == 0) {
                throw new ArithmeticException("На ноль делить нельзя");
            }
            return g / h;
        } else {
            throw new IllegalArgumentException("Неизвестный оператор");
        }
    }
}