package Lec3_Scanner;
import java.util.Scanner;
public class bt2_thongtinSinhVienn {
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("fullname: ");
        String name = sc.nextLine();
        System.out.print("student ID: ");
        int mssv = sc.nextInt();
        sc.nextLine();
        System.out.print("hometown: ");
        String home = sc.nextLine();
        System.out.print("gpa: ");
        float gpa = sc.nextFloat();
        sc.nextLine();
        System.out.print("mayjor: ");
        String mayjor = sc.nextLine();
        System.out.print("scholarship: ");
        Boolean hocbong = sc.nextBoolean();
 }
}
