// Q23.REVERSE COUNTING FROM N TO 1
import java.util.Scanner;
public class reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the last number = "); 
        int last = sc.nextInt();
        for (int i = last; i >= 1; i--) {
            System.out.println(i);
        }
    }
}
