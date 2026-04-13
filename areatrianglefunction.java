// Q48.AREA OF TRIANGLE USING FUNCTION
import java.util.Scanner;

// arguments with no return
// public class areatrianglefunction {
//     void area(float base,float height){
//         float area = (base*height)/2;
//         System.out.println("The area of the triangle is "+area);
//     };
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         areatrianglefunction atf = new areatrianglefunction();
//         System.out.print("enter the base of the triangle = ");
//         float base = sc.nextFloat();
//         System.out.print("enter the height of the triangle = ");
//         float height = sc.nextFloat();
//         atf.area(base, height);
        
//     }
// }


//return wth arguments

public class areatrianglefunction{
    float area(float base, float height){
        float area = (base* height)/2;
        return area;
    };
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        areatrianglefunction atf = new areatrianglefunction();
        System.out.print("enter base = ");
        float base = sc.nextFloat();
        System.out.print("enter height = ");
        float height = sc.nextFloat();
        System.out.println("The area of the traingle is "+atf.area(base, height));
    }
}

