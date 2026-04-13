//Q13.SIMPLE CALCULATOR(SWITCH)
import java.util.Scanner;
public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number 1 = ");
        float num1 = sc.nextFloat();
        System.out.println("Enter the number 2 = ");
        float num2 = sc.nextFloat();
        System.out.println("Enter '+' for addition"+
                           "Enter '-' for subtraction"+
                           "Enter '*' for multiplication"+
                           "Enter '/' for division"
        );
        char calcu = sc.next().charAt(0);

        switch (calcu) {
            case '+':
                System.out.println("the addition is "+(num1 + num2));
                break;
            case '-':
                System.out.println("the subtraction is "+(num1 - num2));
                break;
            case '*':
                System.out.println("the multiplication is "+(num1 * num2));
                break;
            case '/':
                System.out.println("the division is "+(num1 / num2));
                break;
        
            default:
                System.out.println("you have selected the wrong operator");
                break;
        }
    }
}
