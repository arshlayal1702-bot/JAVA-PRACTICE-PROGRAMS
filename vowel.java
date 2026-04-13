// Q3.CHECK IF A CHARACTER IS VOWEL
import java.util.Scanner;
public class vowel {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a alphabet = ");
        char alphabet = sc.next().charAt(0);
        if (alphabet == 'a' ||alphabet == 'e' ||alphabet == 'i' ||alphabet == 'o' ||alphabet == 'u' ||alphabet == 'A' ||alphabet == 'E' ||alphabet == 'I' ||alphabet == 'O' ||alphabet == 'U' ) {
            System.out.println("Vowel");
        }
        else{
            System.out.println("Not Vowel");
        }
    }
}
