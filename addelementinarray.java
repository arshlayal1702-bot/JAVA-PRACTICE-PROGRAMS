// Q37.ADD ELEMENT IN THE ARRAY
// import java.util.Scanner;
// public class addelementinarray {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int arr[] = {4,5,6,7};
//         int add = 8;
//         int newarr[]= new int [arr.length + 1];
//         for (int i = 0; i < arr.length; i++) {
//             newarr[i] = arr[i]; 
//         }
//         newarr[arr.length] = add;

//         for (int i = 0; i < newarr.length; i++) {
//             System.out.println(newarr[i]);
//         }
//     }
    
// }


import java.util.Scanner;
public class addelementinarray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,2,3,4};
        System.out.print("enter the next element = ");
        int add = sc.nextInt();//5
        int newarr[] = new int[arr.length +1];
        for (int i = 0; i < arr.length; i++) {
            newarr[i] = arr[i];
        }
        newarr[arr.length] = add;

        for (int i = 0; i < newarr.length; i++) {
            System.out.println(newarr[i]);
        }
    }
}