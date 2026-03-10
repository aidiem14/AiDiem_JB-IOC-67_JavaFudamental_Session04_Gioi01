package Gioi01;

import java.util.Scanner;

public class SapXepVaTimKiem {
    public static void selectionSort (int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }

            int temp = arr[maxIndex];
            arr[maxIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public static int sequentialSearch (int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }

        return -1;
    }

    public static int binarySearch (int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low)/2;
            if (arr[mid] == key) {
                return mid;
            }
            if (arr[mid] < key) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Nhập kích thước của mảng
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = sc.nextInt();

        //Khởi tạo mảng
        int[] arr = new int[n];
        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i+1) + ": ");
            arr[i] = sc.nextInt();
        }

        selectionSort(arr);

        //In kết quả
        System.out.print("Mảng sau khi sắp xếp giảm dần: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        //Nhập số cần tìm
        System.out.print("\nNhập số cần tìm: ");
        int m = sc.nextInt();

        //Tìm kiếm nhị phần
        System.out.print("Tìm kiếm tuyến tính: Số " + m + " có tại vị trí " + sequentialSearch(arr, m));
        System.out.print("\nTìm kiếm nhị phân: Số " + m + " có tại vị trí " + binarySearch(arr, m));

        sc.close();




    }
}
