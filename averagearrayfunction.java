//Q47.AVERAGE OF ARRAY IN ONE ELEMENT
import java.util.Scanner;

// arguments with no return 
// public class averagearrayfunction {
//     void average(int arr[]){
//         int sum = 0;
//         for (int i = 0; i < arr.length; i++) {
//             sum = sum + arr[i];
//         }
//         float average = (sum/5);
//         System.out.println("the average is "+average);
//     };
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         averagearrayfunction aaf = new averagearrayfunction();
//         int marks[] = {78,74,72,64,62};
//         aaf.average(marks);
//     }
// }

//return with arguments

public class averagearrayfunction{
    float average(int arr[]){
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        float average = sum/5;
        return average;
    };
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        averagearrayfunction aaf = new averagearrayfunction();
        int marks[] = {78,74,72,64,62};
        
        System.out.println("The average is "+aaf.average(marks));
    }
}
