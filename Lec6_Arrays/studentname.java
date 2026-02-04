package Lec6_Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class studentname {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> ttsv = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            System.out.print("nhap ten sinh vien " + (i + 1) + ": ");
            ttsv.add(sc.nextLine());
        }
        System.out.println("danh sach sinh vien: ");
        System.out.println(ttsv);
    }
}
