// Q32.REVERSE DIGIT
import java.util.Scanner;
public class reversedigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the digit = ");
        int digit = sc.nextInt();
        int rem;
            while (digit!=0) {
                rem = digit % 10;
                System.out.print(rem);
                digit = digit / 10;
                
            }
        
    }
}
