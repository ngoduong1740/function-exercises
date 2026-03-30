package Exercises;

import java.util.Scanner;

public class Exercise_02 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập a: ");
        int a = scanner.nextInt();
        System.out.print("Nhập b: ");
        int b = scanner.nextInt();
        System.out.print("Nhập c: ");
        int c = scanner.nextInt();

        System.out.println("UCLN(" + a + ", " + b + ", " + c + ") = " + findGCDOfThreeNumber(a, b, c));
    }

    public static int findGCDOfThreeNumber(int a, int b, int c) {
        return findGCD(findGCD(a, b), c);
    }

    public static int findGCD(int a, int b) {
        int temp1, temp2;
        if (a > b) {
            temp1 = a;
            temp2 = b;
        } else {
            temp1 = b;
            temp2 = a;
        }

        while (temp2 > 0) {
            int temp = temp2;
            temp2 = temp1 % temp2;
            temp1 = temp;
        }

        return temp1;
    }
}
