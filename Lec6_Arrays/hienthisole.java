package Lec6_Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class hienthisole {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> sole = new ArrayList<>();
        System.out.print("nhap so luong n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("nhap n: ");
            sole.add(sc.nextInt());
        }
        System.out.print("cac so le: ");
        for (int i = 0; i < n; i++) {
            if (sole.get(i) % 2 != 0) {
                System.out.print(sole.get(i) + " ");
            }
        }
    }
}
