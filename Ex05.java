package bai5; // Tính tổng các số chẵn và tổng các số lẻ trong mảng 2 chiều:

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Khởi tạo mảng:
        System.out.print("Mời nhập số hàng của mảng: ");
        int soHang = scanner.nextInt();
        System.out.print("Mời nhập số cột của bảng: ");
        int soCot = scanner.nextInt();

        // Khởi taọ mảng 2 chiều
        int[][] mang = new int[soHang][soCot];

        // Nhập các phần tử cho mảng
        System.out.println("Nhập các phần tử cho mảng theo hàng: ");
        for (int i = 0; i < mang.length; i++) {
            for (int j = 0; j < mang[i].length; j++) {
                System.out.printf("Hàng " + (i + 1) + " cột " +  (j + 1) + ": ");
                mang[i][j] = scanner.nextInt();
            }
        }

        // Tính tổng số chẵn và số lẻ
        int tongChan = 0;
        int tongLe = 0;
        for (int i = 0; i < soHang; i++) {
            for (int j = 0; j < soCot; j++) {
                if  (mang[i][j] % 2 == 0) {
                    tongChan += mang[i][j];
                }else
                    tongLe += mang[i][j];
            }
        }

        // In kết quả
        System.out.printf("Tổng số chẵn là: %d\n", tongChan);
        System.out.printf("Tổng số lẻ là: %d\n", tongLe);

        //Đóng scanner
        scanner.close();

    }
}
