package bai6; // Sắp xếp mảng giảm dần và tìm kiếm số

import java.util.Scanner;

public class Ex06 {
        // Hàm sắp xếp chọn (giảm dần)
        public static void selectionSortDesc(int[] arr) {
            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                int maxIndex = i;
                for (int j = i + 1; j < n; j++) {
                    if (arr[j] > arr[maxIndex]) {
                        maxIndex = j;
                    }
                }
                // Đổi chỗ phần tử lớn nhất với arr[i]
                int temp = arr[maxIndex];
                arr[maxIndex] = arr[i];
                arr[i] = temp;
            }
        }

        // Tìm kiếm tuyến tính
        public static int linearSearch(int[] arr, int target) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == target) {
                    return i; // trả về vị trí tìm thấy
                }
            }
            return -1; // không tìm thấy
        }

        // Tìm kiếm nhị phân (trong mảng đã sắp xếp giảm dần)
        public static int binarySearchDesc(int[] arr, int target) {
            int left = 0, right = arr.length - 1;
            while (left <= right) {
                int mid = (left + right) / 2;

                if (arr[mid] == target) {
                    return mid;
                }
                // Vì mảng giảm dần, nên điều kiện đảo ngược
                if (arr[mid] < target) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            return -1; // không tìm thấy
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Nhập mảng
            System.out.print("Nhập kích thước mảng: ");
            int n = sc.nextInt();
            int[] arr = new int[n];

            System.out.print("Nhập các phần tử của mảng:");
            for (int i = 0; i < n; i++) {
                System.out.println();
                arr[i] = sc.nextInt();
            }

            // Nhập số cần tìm
            System.out.print("Nhập số cần tìm: ");
            int target = sc.nextInt();

            // Sắp xếp mảng giảm dần
            selectionSortDesc(arr);
            System.out.print("Mảng sau khi sắp xếp giảm dần: ");
            for (int num : arr) {
                System.out.print(num + " ");
            }
            System.out.println();

            // Tìm kiếm tuyến tính
            int linearResult = linearSearch(arr, target);
            if (linearResult != -1) {
                System.out.println("Tìm kiếm tuyến tính: Phần tử " + target + " tìm thấy tại chỉ số " + linearResult);
            } else {
                System.out.println("Tìm kiếm tuyến tính: Không tìm thấy phần tử " + target);
            }

            // Tìm kiếm nhị phân
            int binaryResult = binarySearchDesc(arr, target);
            if (binaryResult != -1) {
                System.out.println("Tìm kiếm nhị phân: Phần tử " + target + " tìm thấy tại chỉ số " + binaryResult);
            } else {
                System.out.println("Tìm kiếm nhị phân: Không tìm thấy phần tử " + target);
            }
            sc.close();
        }
}