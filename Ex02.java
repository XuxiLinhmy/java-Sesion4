package bai2; // Tính tổng các phần tử trong mảng.

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Khởi tạo mảng
        System.out.println("Mời nhập kích thước cho mảng: ");
        int size = scanner.nextInt();
        int[] array = new int[size];

        System.out.println("Mời nhập giá trị cho mảng: ");
        for (int i = 0; i < size; i++) {
            System.out.print("Giá trị thứ " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        // Tính tổng
        int sum = 0;
        for (int value : array) {
            sum += value;
        }

        // Đầu ra
        System.out.println("Tổng các phần tử trong mảng: " + sum);
    }
}
