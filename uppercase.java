import java.util.Scanner;


//Uppercase for Character

// public class uppercase {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter the alphabet = ");
//         char alphabet = sc.next().charAt(0);
//         char uppercase = Character.toUpperCase(alphabet);
//         System.out.println("The uppercase is "+uppercase);
//     }
// }


//String 

public class uppercase{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the string = ");
        String name = sc.nextLine();
        System.out.println("The string is "+name);
        String uppercase = name.toUpperCase();
        System.out.println("The Upper case of the name is "+uppercase);
    }
}