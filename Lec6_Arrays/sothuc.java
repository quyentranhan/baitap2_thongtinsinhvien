package Lec6_Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class sothuc {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> sothuc = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            System.out.print("nhap so thuc " + (i + 1) + ": ");
            sothuc.add(sc.nextInt());
        }
        System.out.println("cac so thuc vua nhap: ");
        System.out.println(sothuc);
    }
}
