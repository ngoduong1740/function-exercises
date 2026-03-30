package Exercises;

import java.util.Scanner;

public class Exercise_10 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        double sum = 0;
        for (int i = 2; i <= 2 * n; i += 2) {
            sum += 1.0 / calculateFactorial(i);
        }

        System.out.println("S = " + sum);
    }

    public static int calculateFactorial(int number) {
        int result = 1;
        for (int i = 1; i <= number; i++) {
            result *= i;
        }
        return result;
    }
}
