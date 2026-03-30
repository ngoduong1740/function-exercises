package Exercises;

import java.util.Scanner;

public class Exercise_03 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập a: ");
        double a = scanner.nextDouble();
        System.out.print("Nhập b: ");
        double b = scanner.nextDouble();
        System.out.print("Nhập c: ");
        double c = scanner.nextDouble();

        System.out.printf("congPhanNguyen(%.2f, %.2f) = %d", a, b, congPhanNguyen(a, b));
        System.out.println("");
        System.out.printf("congPhanNguyen(%.2f, %.2f, %.2f) = %d", a, b, c, congPhanNguyen(a, b, c));
        System.out.println("");
    }

    public static int congPhanNguyen(double a, double b) {
        return (int) a + (int) b;
    }

    public static int congPhanNguyen(double a, double b, double c) {
        return (int) a + (int) b + (int) c;
    }
}
