// Q34. SEARCH ELEMENT IN 1D ARRAY
import java.util.Scanner;

public class search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {45,55,65,85};
        System.out.print("enter the search element = ");
        int search = sc.nextInt();
        boolean found = false;
        for(int i = 0; i < arr.length; i++){
            if (search == arr[i]) {
                System.out.println("available: "+search);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("not available: "+search);
        }
    }
}