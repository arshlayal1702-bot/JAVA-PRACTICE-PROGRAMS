// Q7.CHECK IF YEAR IS A LEAP YEAR
import java.util.Scanner;
public class leapyear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the year ");
        int year = sc.nextInt();
        if (year%4 == 0&& year%100 != 0 || year%400 == 0) {
            System.out.println("The "+year+" is a Leap Year");
        }
        else{
            System.out.println("The "+year+" is not a Leap year");
        }
    }
}
