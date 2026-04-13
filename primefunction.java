// Q50.PRIME NO. USING FUNCTION

import java.util.Scanner;

// argument with no return

// public class primefunction {
//     void prime(int number){
//         int count = 0;
//         for (int i = 1; i <= number; i++) {
//             if (number %i ==0) {
//                 count++;
//             }
//         }
//         if (count ==2) {
//             System.out.println(number+" is a PRIME Number");
//         }
//         else{
//             System.out.println(number+" is a COMPOSITE Number");
//         }
//     };
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         primefunction pf = new primefunction();
//         System.out.print("enter the number = ");
//         int number = sc.nextInt();
//         pf.prime(number);
//     }
// }


// return with arguments


public class primefunction {
    
    // Method to check if a number is prime
    boolean prime(int number) {
        if (number <= 1) {
            return false; // 0 and 1 are not prime
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false; // divisible → not prime
            }
        }
        return true; // prime if no divisors found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        primefunction pf = new primefunction();

        System.out.print("Enter the number = ");
        int number = sc.nextInt();

        if (pf.prime(number)) {
            System.out.println("PRIME NUMBER");
        } else {
            System.out.println("COMPOSITE NUMBER");
        }
    }
}