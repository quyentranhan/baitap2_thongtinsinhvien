package Lec6_Arrays;

import java.util.Scanner;

public class baitap {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap kich thuoc: ");
        int n = sc.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("nhap so nguyen: ");
            numbers[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            System.out.println("cac so nguyen: " + numbers[i]);
        }
    }
}
