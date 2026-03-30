package Exercises;

import java.util.Scanner;

public class Exercise_06 {
    static Scanner scanner = new Scanner(System.in);

    static int n;

    static String fullName1;
    static int age1;
    static String gender1;
    static int salary1;
    static double gpa1;

    static String fullName2;
    static int age2;
    static String gender2;
    static int salary2;
    static double gpa2;

    static String fullName3;
    static int age3;
    static String gender3;
    static int salary3;
    static double gpa3;

    static String fullName4;
    static int age4;
    static String gender4;
    static int salary4;
    static double gpa4;

    static String fullName5;
    static int age5;
    static String gender5;
    static int salary5;
    static double gpa5;

    public static void Solution() {
        System.out.print("Nhập số lượng nhân viên: ");
        n = Integer.valueOf(scanner.nextLine());

        nhap();
        xuat();
    }

    public static void nhap() {
        while (true) {
            System.out.println("Nhập thông tin cho nhân viên nào?");
            System.out.print("1-" + n +" (0 để thoát): ");
            int index = Integer.valueOf(scanner.nextLine());

            if (index == 0) {
                break;
            } else if (index < 1 || index > n) {
                continue;
            }

            switch (index) {
                case 1:
                    System.out.print("Nhập họ tên: ");
                    fullName1 = scanner.nextLine();

                    System.out.print("Nhập tuổi: ");
                    age1 = Integer.valueOf(scanner.nextLine());

                    System.out.print("Nhập giới tính: ");
                    gender1 = scanner.nextLine();

                    System.out.print("Nhập mức lương cơ bản: ");
                    salary1 = Integer.valueOf(scanner.nextLine());

                    System.out.print("Nhập điểm trung bình tốt nghiệp đại học: ");
                    gpa1 = Double.valueOf(scanner.nextLine());

                    break;
                case 2:
                    System.out.print("Nhập họ tên: ");
                    fullName2 = scanner.nextLine();

                    System.out.print("Nhập tuổi: ");
                    age2 = Integer.valueOf(scanner.nextLine());

                    System.out.print("Nhập giới tính: ");
                    gender2 = scanner.nextLine();

                    System.out.print("Nhập mức lương cơ bản: ");
                    salary2 = Integer.valueOf(scanner.nextLine());

                    System.out.print("Nhập điểm trung bình tốt nghiệp đại học: ");
                    gpa2 = Double.valueOf(scanner.nextLine());

                    break;
                case 3:
                    System.out.print("Nhập họ tên: ");
                    fullName3 = scanner.nextLine();

                    System.out.print("Nhập tuổi: ");
                    age3 = Integer.valueOf(scanner.nextLine());

                    System.out.print("Nhập giới tính: ");
                    gender3 = scanner.nextLine();

                    System.out.print("Nhập mức lương cơ bản: ");
                    salary3 = Integer.valueOf(scanner.nextLine());

                    System.out.print("Nhập điểm trung bình tốt nghiệp đại học: ");
                    gpa3 = Double.valueOf(scanner.nextLine());

                    break;
                case 4:
                    System.out.print("Nhập họ tên: ");
                    fullName4 = scanner.nextLine();

                    System.out.print("Nhập tuổi: ");
                    age4 = Integer.valueOf(scanner.nextLine());

                    System.out.print("Nhập giới tính: ");
                    gender4 = scanner.nextLine();

                    System.out.print("Nhập mức lương cơ bản: ");
                    salary4 = Integer.valueOf(scanner.nextLine());

                    System.out.print("Nhập điểm trung bình tốt nghiệp đại học: ");
                    gpa4 = Double.valueOf(scanner.nextLine());

                    break;
                case 5:
                    System.out.print("Nhập họ tên: ");
                    fullName5 = scanner.nextLine();

                    System.out.print("Nhập tuổi: ");
                    age5 = Integer.valueOf(scanner.nextLine());

                    System.out.print("Nhập giới tính: ");
                    gender5 = scanner.nextLine();

                    System.out.print("Nhập mức lương cơ bản: ");
                    salary5 = Integer.valueOf(scanner.nextLine());

                    System.out.print("Nhập điểm trung bình tốt nghiệp đại học: ");
                    gpa5 = Double.valueOf(scanner.nextLine());

                    break;
            }
        }


    }

    public static void xuat() {
        for (int i = 1; i <= n; i++) {
            System.out.println("");
            switch (i) {
                case 1:
                    System.out.println("Nhân viên 1:");
                    System.out.println("Họ tên: " + fullName1);
                    System.out.println("Tuổi: " + age1);
                    System.out.println("Giới tính: " + gender1);
                    System.out.println("Mức lương cơ bản: " + salary1);
                    System.out.println("Điểm trung bình tốt nghiệp đại học: " + gpa1);
                    break;
                case 2:
                    System.out.println("Nhân viên 2");
                    System.out.println("Họ tên: " + fullName2);
                    System.out.println("Tuổi: " + age2);
                    System.out.println("Giới tính: " + gender2);
                    System.out.println("Mức lương cơ bản: " + salary2);
                    System.out.println("Điểm trung bình tốt nghiệp đại học: " + gpa2);
                    break;
                case 3:
                    System.out.println("Nhân viên 3:");
                    System.out.println("Họ tên: " + fullName3);
                    System.out.println("Tuổi: " + age3);
                    System.out.println("Giới tính: " + gender3);
                    System.out.println("Mức lương cơ bản: " + salary3);
                    System.out.println("Điểm trung bình tốt nghiệp đại học: " + gpa3);
                    break;
                case 4:
                    System.out.println("Nhân viên 4:");
                    System.out.println("Họ tên: " + fullName4);
                    System.out.println("Tuổi: " + age4);
                    System.out.println("Giới tính: " + gender4);
                    System.out.println("Mức lương cơ bản: " + salary4);
                    System.out.println("Điểm trung bình tốt nghiệp đại học: " + gpa4);
                    break;
                case 5:
                    System.out.println("Nhân viên 5:");
                    System.out.println("Họ tên: " + fullName5);
                    System.out.println("Tuổi: " + age5);
                    System.out.println("Giới tính: " + gender5);
                    System.out.println("Mức lương cơ bản: " + salary5);
                    System.out.println("Điểm trung bình tốt nghiệp đại học: " + gpa5);
                    break;
            }
        }
    }
}
