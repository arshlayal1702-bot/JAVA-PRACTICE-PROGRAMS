// Q39.TWO D ARRAY
// import java.util.Scanner;
// public class twodarray {
//     public static void main(String[] args) {
//         int arr[][] = {{1,2,3},{4,5,6}};
//         for (int i = 0; i < 2; i++) {
//             for (int j = 0; j < 3; j++) {
//                 System.out.print(arr[i][j]+" ");
//             }
//             System.out.println();
//         }
//     }
// }



import java.util.Scanner;
public class twodarray{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the total rows = ");
        int rows = sc.nextInt();
        System.out.print("enter the total columns = ");
        int columns = sc.nextInt();
        int arr[][] = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print("enter the index ["+i+","+j+"] = ");
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print("index ["+i+","+j+"]"+" = "+arr[i][j]+"  ");
            }
            System.out.println();
        }
    }
}