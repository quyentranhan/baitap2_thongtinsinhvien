package Lec6_Arrays;
import java.util.ArrayList;
import java.util.Scanner;
public class mangdong {
    public static void nhapMang(ArrayList<Integer> songuyen, Scanner sc) {
        System.out.print("nhap so luong n: ");
        int n = sc.nextInt();
        for ( int i = 0; i<n; i++) {
            System.out.print("nhap n: ");
            songuyen.add(sc.nextInt());
        }
    }
    
    public static void xuatMang(ArrayList<Integer> songuyen) {
        System.out.print("cac gia tri vua nhap: ");
        for ( int i=0; i<songuyen.size(); i++ ) {
            System.out.print(songuyen.get(i) + " ");
        }
        System.out.println();
    }
    
    public static void soChan(ArrayList<Integer> songuyen) {
        int dem = 0;
        System.out.println("cac so chan trong mang tai ");
        for ( int i=0;  i<songuyen.size(); i++ ) {
            if ( songuyen.get(i) % 2 == 0 ) {
                System.out.println("vi tri " + i + ": " + songuyen.get(i));
                dem++;
            }
        }
        System.out.println("tong so luong so chan: " + dem);
    }
    
    public static int tongGiaTri(ArrayList<Integer> songuyen) {
        int tong = 0;
        for ( int i=0; i<songuyen.size(); i++ ) {
            tong += songuyen.get(i);
        }
        return tong;
    }
    
    public static void xoaGiaTri(ArrayList<Integer> songuyen) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap gia tr muon xoa: ");
        int xoa = sc.nextInt();
        for ( int i=0; i<songuyen.size(); i++ ) {
            if ( songuyen.get(i) == xoa ) {
                songuyen.remove(i);
                System.out.println("nhap gia tri muon xoa: " + xoa);
            }
        }
        System.out.println("mang sau khi da xoa gia tri: " + songuyen);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        ArrayList<Integer> songuyen = new ArrayList<>();
        nhapMang(songuyen,sc);
        xuatMang(songuyen);
        soChan(songuyen);
        System.out.println("tong cac gia tri: " + tongGiaTri(songuyen));
        xoaGiaTri(songuyen);
    }
}

       