// Q31.PRINT NUMBERS DIVISIBLE BY 5 FROM 1 TO N
import java.util.Scanner;
public class divisible5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the n = ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            if (i%5 == 0) {
                System.out.println(i);
            }
        }
    }
}
