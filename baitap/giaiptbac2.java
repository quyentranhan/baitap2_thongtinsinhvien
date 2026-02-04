package baitap;

import java.util.Scanner;

public class giaiptbac2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap so a: ");
        int a = sc.nextInt();
        System.out.print("nhap so b: ");
        int b = sc.nextInt();
        System.out.print("nhap so c: ");
        int c = sc.nextInt();
        if (a == 0) {
            System.out.println("nhap so a khac 0: ");
        } else { //tinh delta
            int delta = b * b - 4 * a * c;
            if (delta > 0) {
                System.out.println("phuong trinh co 2 nghiem phan biet");
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                System.out.println("x1 = " + x1);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.println("x2 = " + x2);
            } else if (delta < 0) {
                System.out.println("phuong trinh vo nghiem");
            } else if (delta == 0) {
                double x = -b / (2 * a);
                System.out.println("phuong trinh co nghiem kep " + x);
            }
        }
    }
}
