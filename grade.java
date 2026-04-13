// Q14.GRADE A B C D (SWITCH)
import java.util.Scanner;
public class grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the grade");
        char grade = sc.next().charAt(0);
        switch (grade) {
            case 'a':
                System.out.println("marks between 90 to 100");
                break;
        
            case 'b':
                System.out.println("marks between 80 to 90");
                break;
        
            case 'c':
                System.out.println("marks between 70 to 80");
                break;
        
            case 'd':
                System.out.println("marks between 60 to 70");
                break;
        
            case 'e':
                System.out.println("marks between 50 to 60");
                break;
        
            default:
                System.out.println("fail (marks bwetween 0 to 50)");
                break;
        }
    }
}
