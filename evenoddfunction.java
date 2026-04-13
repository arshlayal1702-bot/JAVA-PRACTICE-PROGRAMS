//Q43.EVEN ODD FUNCTION

// With Arguments and without return 
import java.util.Scanner;
// public class evenoddfunction {
//     void evenodd(int a){
//         if (a % 2==0) {
//             System.out.print(a+" is a even number");
//         }
//         else{
//             System.out.print(a+" is a odd number");
//         }
//     };
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         evenoddfunction eo = new evenoddfunction();
//         System.out.print("enter the number = ");
//         int number = sc.nextInt();
//         eo.evenodd(number);
//     }
// }


//Without Arguments with Return

// public class evenoddfunction{
//     int a;
//     int evenodd(){
//         return a;
//     };
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         evenoddfunction eof = new evenoddfunction();
//         System.out.print("enter the number = ");
//         eof.a = sc.nextInt();
//         if (eof.a%2==0) {
//             System.out.print(eof.a+" is even number");
//         }
//         else{
//             System.out.print(eof.a+" is odd number");

//         }

//     }
// }

//With Return With Arguments
public class evenoddfunction{
    int main(int a){
        if (a%2==0) {
            System.out.print(a+" is even number");
        }
        else{
            System.out.print(a+" is odd number");
        }
        return a;
    };
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        evenoddfunction eof = new evenoddfunction();
        System.out.print("enter a number = ");
        int number  = sc.nextInt();
        eof.main(number);
    }
}