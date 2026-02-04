package baitap;

import java.util.Scanner;

public class demvahienthiso { //cac so chia het cho 3 va 5 trong doan tu 1 den n, n nhap tu ban phim

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap n: ");
        int n = sc.nextInt();
        int sodem = 0;
        System.out.print("cac so chia het cho 3 va 5 la: ");
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print(i + " ");
                sodem++;
            }
        }
    }
}
