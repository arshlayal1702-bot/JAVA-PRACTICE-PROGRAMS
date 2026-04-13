import java.util.Scanner;

public class blood
{
    public static void main(String args[])
    {
        Scanner bc = new Scanner(System.in);

        System.out.print("enter the age = ");
        int age = bc.nextInt();
        System.out.print("enter the weight = ");
        float weight = bc.nextFloat();
         
        if(age>18&&weight>50)
        {
            System.out.println("eligible to donate blood");
        }
        else{
            System.out.println("not eligible");
        }
    }
}