// Q6. Average 
import java.util.Scanner;
public class avg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the marks of English");
        float English = sc.nextFloat();
        System.out.println("enter the marks of Punjabi");
        float Punjabi = sc.nextFloat();
        System.out.println("enter the marks of Polscience");
        float Polscience = sc.nextFloat();
        System.out.println("enter the marks of Physical");
        float Physical = sc.nextFloat();
        System.out.println("enter the marks of Economics");
        float Economics = sc.nextFloat();
        System.out.println("the average is "+((English + Punjabi + Polscience + Economics + Physical)/5));
    }
}
