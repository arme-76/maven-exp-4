package org.example;
import java.util.Scanner;
public class p4 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: ");
            double a = sc.nextDouble();

            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            double add = a + b;
            double sub = a - b;
            double mul = a * b;

            System.out.println("Addition: " + add);
            System.out.println("Subtraction: " + sub);
            System.out.println("Multiplication: " + mul);

            if (b != 0) {
                double div = a / b;
                System.out.println("Division: " + div);
            } else {
                System.out.println("Division: Cannot divide by zero");
            }

            sc.close();
        }
    }