package com.kiklex.calculator;

import com.kiklex.calculator.calculator.Calculator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        String text;

        while (true) {
            text = scan.nextLine();

            if (text.equals("exit")) {
                break;
            }

            String[] parts = text.trim().split("\\s+");

            if (parts.length == 3) {
                try {
                    int a = Integer.parseInt(parts[0]);
                    String operator = parts[1];
                    int b = Integer.parseInt(parts[2]);

                    int result = Calculator.calculate(a, b, operator);

                    System.out.println(a + " " + operator + " " + b + " = " + result);

                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: введено не число");

                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }

            } else {
                System.out.println("Ошибка: неверный формат");
            }
        }

        scan.close();
    }
}