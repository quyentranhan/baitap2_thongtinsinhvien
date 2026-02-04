package Lec6_Arrays;

import java.util.Scanner;
import java.util.Arrays;

public class baitaptonghop {

    public static void hienThiMang(int a[], int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void daoNguocMang(int a[], int n) {
        int temp;
        for (int i = 0; i < n / 2; i++) {
            temp = a[i];
            a[i] = a[n - 1 - i];
            a[n - 1 - i] = temp;
        }
    }

    public static void soChan(int a[], int n) {
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 == 0) {
                System.out.print(a[i] + " ");
            }
        }
    }

    public static int tongChiaHet(int a[], int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] % 3 == 0 && a[i] % 5 == 0) {
                sum += a[i];
            }
        }
        return sum;
    }

    public static void sapXepMangTang(int a[], int n) {
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
    }

    public static void sapXepMangGiam(int a[], int n) {
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] < a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap so luong phan tu: ");
        int n = sc.nextInt();
        int a[] = new int[100];
        for (int i = 0; i < n; i++) {
            System.out.print("nhap n: ");
            a[i] = sc.nextInt();
        }
        System.out.print("mang da nhap la: ");
        hienThiMang(a, n);
        System.out.print("mang sau khi da dao nguoc la: ");
        daoNguocMang(a, n);
        hienThiMang(a, n);
        System.out.print("cac so chan trong mang la: ");
        soChan(a, n);
        System.out.println();
        int tong = tongChiaHet(a, n);
        System.out.print("tong cac so chia het cho 3 va 5 la: " + tong);
        System.out.println( );
        System.out.print("mang sap xep tang dan: ");
        sapXepMangTang(a, n);
        hienThiMang(a, n);
        System.out.print("mang sap xep giam dan: ");
        sapXepMangGiam(a, n);
        hienThiMang(a, n);
    }
}
