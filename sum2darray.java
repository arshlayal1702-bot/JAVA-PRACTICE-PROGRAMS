// Q40.SUM IN 2D ARRAY
import java.util.Scanner;
public class sum2darray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the rows = ");
        int rows = sc.nextInt();
        System.out.print("enter the columns = ");
        int columns = sc.nextInt();
        int arr[][] = new int[rows][columns];
        int add = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print("enter the index ["+i+","+j+"]");
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                add = add + arr[i][j];
            }
        }
        System.out.print("Addition of the array is "+add);
    }
}
