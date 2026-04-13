import java.util.Scanner;
public class swap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a = ");
        int a = sc.nextInt();
        System.out.println("enter b = ");
        int b = sc.nextInt();
        a = a+b;
        b= a-b;
        a=a-b;
        System.out.println("new a is "+a);
        System.out.println("new b is "+b);

    }    
}
