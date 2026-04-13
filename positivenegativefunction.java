import java.util.Scanner;

public class positivenegativefunction {
    void number(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>0) {
                System.out.println((i+1)+" element = "+arr[i]+" that is positive number");
            }
            else if (arr[i]<0) {
                System.out.println((i+1)+" element = "+arr[i]+" that is negative number");
            }
            else{
                System.out.println((i+1)+" element = "+arr[i]+" that is zero");
            }
        }
    };
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        positivenegativefunction pnf = new positivenegativefunction();
        System.out.print("enter the length of the array = ");
        int length = sc.nextInt();
        int arr[] = new int[length];
        for (int i = 0; i < length; i++) {
            System.out.print("enter the number "+(i+1)+" = ");
            arr[i] = sc.nextInt();
        }
        pnf.number(arr);
    }
}
