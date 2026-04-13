// Q27.COUNT DIGIT IN A NO.
import java.util.Scanner;
public class countdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number = ");
        int number = sc.nextInt();//9464
        int count = 1;
        int rem;
        for (int i = 1; i <= number; i++) {
            rem = number % 10;
            number = number/10;
            count ++;
        }
        System.out.println("The digits are "+count);
    }
}
