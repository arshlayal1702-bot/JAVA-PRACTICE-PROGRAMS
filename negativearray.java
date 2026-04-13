// Q36.PRINT NEGATIVE ELEMENTS IN ARRAY 
import java.util.Scanner;
public class negativearray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.print("enter the length of the array = ");
        int length = sc.nextInt();
        int arr[] = new int[length];
        for (int i = 0; i < length; i++) {
            System.out.print("enter the element "+(i+1)+" = ");
            arr[i] = sc.nextInt();
        }
        
        for (int i = 0; i < length; i++) {
            if (arr[i]<0) {
                System.out.println(arr[i]);
            }
        }
    }
}
