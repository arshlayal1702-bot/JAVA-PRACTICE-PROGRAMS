
import java.util.Scanner;
public class sumofdigits {
    public static void main(String[] args) {
        Scanner bc = new Scanner(System.in);
        System.out.println("enter the digit");
        int digit = bc.nextInt();
        int sum = 0;
        int remainder = 0;
        for (int i = 0;digit!=0; i++) {
            remainder = digit % 10;
            digit = digit/10;
            sum = sum + digit;
        }
        System.out.println(sum);
    }


  
}
