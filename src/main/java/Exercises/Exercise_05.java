package Exercises;

import java.util.Scanner;

public class Exercise_05 {
    static String fullName;
    static int age;
    static String gender;
    static int salary;
    static double gpa;

    public static void Solution() {
        nhap();
        xuat();
    }

    public static void nhap() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập họ tên: ");
        fullName = scanner.nextLine();

        System.out.print("Nhập tuổi: ");
        age = Integer.valueOf(scanner.nextLine());

        System.out.print("Nhập giới tính: ");
        gender = scanner.nextLine();

        System.out.print("Nhập mức lương cơ bản: ");
        salary = scanner.nextInt();

        System.out.print("Nhập điểm trung bình tốt nghiệp đại học: ");
        gpa = scanner.nextDouble();
    }

    public static void xuat() {
        System.out.println("Họ tên: " + fullName);
        System.out.println("Tuổi: " + age);
        System.out.println("Giới tính: " + gender);
        System.out.println("Mức lương cơ bản: " + salary);
        System.out.println("Điểm trung bình tốt nghiệp đại học: " + gpa);
    }
}
