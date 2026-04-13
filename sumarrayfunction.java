//Q45.SUM OF ARRAY ELEMENT IN FUNCTION

import java.util.Scanner;

//with arguments no return 

public class sumarrayfunction {
    void addition(int arr[]){
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.print("The sum is "+sum);
    };
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sumarrayfunction saf = new sumarrayfunction();
        System.out.print("enter the length of the array = ");
        int length = sc.nextInt();

        int array[] = new int[length];
        
        for (int i = 0; i < length; i++) {
            System.out.print("enter the element "+(i+1)+" in the array = ");
            array[i] = sc.nextInt(); 
        }
        saf.addition(array);
    }
}
