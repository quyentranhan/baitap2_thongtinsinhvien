package baitap;

import java.util.Scanner;

public class tongcacso { //tong cac so tu 1-n, n nhap tu ban phim

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap n: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + i ;
        }
        System.out.println("tong cac so tu 1 den " + n + " la: " + sum);
    }
}
