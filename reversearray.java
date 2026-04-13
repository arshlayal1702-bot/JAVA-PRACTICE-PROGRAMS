// Q35.REVERSE ARRAY
import java.util.Scanner;
public class reversearray {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the length of the array = ");
        int length = sc.nextInt();
        int arr[] = new int [length];
        
        for (int i = 0; i < length; i++) {
            System.out.print("Enter the element "+(i+1)+" = ");
            arr[i] = sc.nextInt();
        }
        System.err.println("After reversed ");
        for (int i = length-1; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}
