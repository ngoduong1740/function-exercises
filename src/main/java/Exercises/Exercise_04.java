package Exercises;

import java.util.Scanner;

public class Exercise_04 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số nguyên thứ nhất: ");
        int a1 = scanner.nextInt();
        System.out.print("Nhập số nguyên thứ hai: ");
        int b1 = scanner.nextInt();
        System.out.print("Nhập số thực thứ nhất: ");
        double a2 = scanner.nextDouble();
        System.out.print("Nhập số thực thứ hai: ");
        double b2 = scanner.nextDouble();

        System.out.println("nhan2So(" + a1 + ", " + b1 + ") = " + nhan2So(a1, b1));
        System.out.println("nhan2So(" + a2 + ", " + b2 + ") = " + nhan2So(a2, b2));
    }

    public static int nhan2So(int a, int b) {
        return a * b;
    }

    public static double nhan2So(double a, double b) {
        return a * b;
    }
}
