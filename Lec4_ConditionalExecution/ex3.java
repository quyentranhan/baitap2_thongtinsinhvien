package Lec4_ConditionalExecution;
import java.util.Scanner;
public class ex3 {
    public static int findMaxNumber(int a, int b) {
        if (a>b) {
            return a;
        } else {
            return b;
        }
    }
    public static void main (String [] args ) {
        Scanner sc = new Scanner (System.in);
        System.out.print("nhap a: ");
        int a = sc.nextInt();
        System.out.print("nhap b: ");
        int b = sc.nextInt();
        System.out.println("max number = " + findMaxNumber(a,b));
    }
}
