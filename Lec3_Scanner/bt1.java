package Lec3_Scanner;
import java.util.Scanner;
public class bt1 {
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("enter fullname: ");
        String fullname = sc.nextLine();
        System.out.print("enter student ID: ");
        int studentID = sc.nextInt();
        System.out.println("fullname: " + fullname + "\nStudentID: " + studentID);
    }
}
