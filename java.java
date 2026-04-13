// Q1.FIND THE GREATER NO. BETWEEN 2 NO.S.
import java.util.Scanner;
public class java{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number = ");
        int num = sc.nextInt();
        System.out.println("enter the number 2 = ");
        float num2 = sc.nextFloat();

        if(num>num2){
            System.out.println("the num "+num+" is greater");

        }
        else{
            System.out.println("the num "+num2+" is greater");
        }
    }
}