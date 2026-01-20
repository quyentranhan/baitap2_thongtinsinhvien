package Lec6_Arrays;

import java.util.*;

public class weather {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many days' temperatures? ");
        int day = sc.nextInt();
        int[] temps = new int[day];
        int sum = 0;
        for (int i = 0; i < day; i++) {
            System.out.print("Day " + (i + 1) + " 's high temp: ");
            temps[i] = sc.nextInt();
            sum += temps[i];
        }
        double average = (double) sum / day;
        int count = 0;
        for (int i = 0; i < day; i++) {
            if (temps[i] > average) {
                count++;
            }
        }
        System.out.printf("Average temp = %.1f ", average);
        System.out.println();
        System.out.println(count + " days above average");
        System.out.println("Temperatures: " + Arrays.toString(temps));
        Arrays.sort(temps);
        System.out.println("Two coldest days: " + temps[0] + ", " + temps[1]);
        System.out.println("Two coldest days: " + temps[temps.length - 1] + ", " + temps[temps.length - 2]);
    }
}
