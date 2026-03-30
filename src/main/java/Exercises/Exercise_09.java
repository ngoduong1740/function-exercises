package Exercises;

import java.util.Scanner;

public class Exercise_09 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Giá 1 chai sữa: ");
        int a = scanner.nextInt();
        System.out.print("Giá bán lại chai đã dùng: ");
        int b = scanner.nextInt();
        System.out.print("Số tiền đang có: ");
        int c = scanner.nextInt();

        maxMilkBottles(a, b, c);
    }

    public static void maxMilkBottles(int a, int b, int c) {
        int i = 0;
        while (c >= a) {
            c = c - a + b;
            i++;
        }

        System.out.println("Có thể uống " + i + " chai sữa.");
        System.out.println("Còn dư lại " + c + " VNĐ.");
    }
}
