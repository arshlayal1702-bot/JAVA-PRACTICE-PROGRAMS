// Q42.FUNCTIONS
// with parameter without return
import java.util.Scanner;
// public class function {
//     void arsh(int a, int b){

//         System.out.println("Addition is "+(a+b));
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         function f = new function();
//         System.out.print("enter the value of a = ");
//         int a= sc.nextInt();
//         System.out.print("enter the value of b = ");
//         int b= sc.nextInt();
//         f.arsh(a,b);
//     }
// }

//With parameters and with return

// public class function {
//     int add(int a,int b){
//         System.out.print("the addition is ");
//         return a+b;
//     };
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         function f = new function();
//         System.out.print("enter the value of number 1 = ");
//         int number1 = sc.nextInt();
//         System.out.print("enter the value of number 2 = ");
//         int number2 = sc.nextInt();
//         int result = f.add(number1, number2);
//         System.out.print("the addition is "+result);
//     }
// }


//Without parameters and with return 

public class function{
    int a;
    int b;
    
    int add(){
        return a + b;
    }

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        function f = new function();
        System.out.print("enter the number 1 = ");
        f.a = sc.nextInt();
        System.out.print("enter the number 2 = ");
        f.b = sc.nextInt();
        int result = f.add();
        System.out.println("the addition is "+result);
    }
}