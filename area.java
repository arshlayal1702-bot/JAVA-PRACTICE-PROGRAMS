// Q16.MENU DRIVEN PROGRAME AREA OF SHAPES CIRCLE,TRIANGLE,RECTANGLE  (SWITCH)
import java.util.Scanner;
public class area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter c to find the area of Circle");
        System.out.println("enter t to find the area of Triangle");
        System.out.println("enter r to find the area of Rectangle");
        char shapes = sc.next().charAt(0);
        switch (shapes) {
            case 'c':
                System.out.print("enter the radius of the circle = ");
                float radius = sc.nextFloat();
                System.out.println("The area of the Circle is "+(3.14 * radius*radius));
                break;
        
            case 't':
                System.out.print("enter the base of the triangle = ");
                float base = sc.nextFloat();
                System.out.print("enter the height of the triangle = ");
                float height = sc.nextFloat();
                System.out.println("The area of the Circle is "+(0.5 * base*height));
                break;
        
            case 'r':
                System.out.println("enter the length of the rectangle");
                float length = sc.nextFloat();
                System.out.println("enter the Breadth of the rectangle");
                float breadth = sc.nextFloat();
                System.out.println("The area of the Circle is "+(length*breadth));
                break;
        
            default:
                System.out.print("You have entered the wrong ");
                break;
        }
    }
}
