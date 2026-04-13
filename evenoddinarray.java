// Q38.FIND ELEMENT IN ARRAY EVEN OR ODD
import java.util.Scanner;
public class evenoddinarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the length of the array = ");
        int length = sc.nextInt();
        int arr[] = new int [length];
        for (int i = 0; i < length; i++) {
            System.out.print("enter the element "+(i+1)+" = ");
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < length; i++) {
            if (arr[i]%2==0) {
                System.out.println("The element "+(i+1)+" is "+arr[i]+" and it is EVEN");
            }
            else{
                System.out.println("The element "+(i+1)+" is "+arr[i]+" and it is ODD");
                
            }
        }
    }
}
