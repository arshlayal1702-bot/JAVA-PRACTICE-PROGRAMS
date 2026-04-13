// Q4.FIND THE LARGEST AMONG THREE NO.S
import java.util.Scanner;
public class largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number 1 = ");
        int num1 = sc.nextInt();
        System.out.println("Enter the number 2 = ");
        int num2 = sc.nextInt();
        System.out.println("Enter the number 3 = ");
        int num3 = sc.nextInt();
        if (num1>num2 && num1>num3) {
            System.out.println(+num1+" number is largest");
        }
        else if (num2>num1 && num2>num3) {
            System.out.println(+num1+" number is largest");
        }
        else{
            System.out.println(+num3+" number is largest");
        }
    }
}
