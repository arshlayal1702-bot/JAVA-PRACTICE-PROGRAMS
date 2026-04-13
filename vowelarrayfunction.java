import java.util.Scanner;

// argument with no return value

// public class vowelarrayfunction {
//     void vowel(char arr[]){
//         int count = 0;
//         for (int i = 0; i < arr.length; i++) {
//             if (arr[i]=='a'||arr[i]=='u'||arr[i]=='o'||arr[i]=='i'||arr[i]=='e'||arr[i]=='U'||arr[i]=='O'||arr[i]=='I'||arr[i]=='E'||arr[i]=='A') {
//                 count++;
//             }
//         }
//         System.out.println("Total vowels in array = "+count);
//     };
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         vowelarrayfunction vaf = new vowelarrayfunction();
//         System.out.print("enter the length of the array = ");
//         int length = sc.nextInt();

        
//         char arr[] = new char[length];
//         for (int i = 0; i < length; i++) {
//             System.out.print("enter the element "+(i+1)+" = ");
//             arr[i] = sc.next().charAt(0);
//         }
        
//         vaf.vowel(arr);


//     }
// }

// return with argument

public class vowelarrayfunction {
    int vowel(char arr[]){
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
             if (arr[i]=='a'||arr[i]=='u'||arr[i]=='o'||arr[i]=='i'||arr[i]=='e'||arr[i]=='U'||arr[i]=='O'||arr[i]=='I'||arr[i]=='E'||arr[i]=='A') {
                count++;
             }
        }
        return count;
    };

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        vowelarrayfunction vaf = new vowelarrayfunction();
        System.out.print("enter the length of the array = ");
        int length = sc.nextInt();
        char arr[] = new char[length];
        for (int i = 0; i < length; i++) {
            System.out.print("enter the element "+(i+1)+" = ");
            arr[i] = sc.next().charAt(0);
        }
        int vowelcount = vaf.vowel(arr);
        System.out.println("Total vowels = "+vowelcount);

        

    }
    
}