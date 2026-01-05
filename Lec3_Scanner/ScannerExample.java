package Lec3_Scanner;
import java.util.Scanner;
public class ScannerExample {
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a boolean: ");
        boolean b = sc.nextBoolean();
        System.out.println(b);
    }
}
