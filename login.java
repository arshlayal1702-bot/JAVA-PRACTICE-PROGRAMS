import java.util.Scanner;

public class login
{
    public static void main(String args[])
    {
        Scanner bc = new Scanner(System.in);

        System.out.println("enter the username = ");
        String username = bc.nextLine(); 
        

        if (username.equals("arsh")) {
            System.out.println("correct username");
            System.out.print("enter the password = ");
            String password = bc.nextLine();
            if (password == "madhavbansal") {
                System.out.println("correct password");
            }
            else{
                System.out.println("incorrect password");
            }
        }
        else
        {
            System.out.println("incorrect username");            
        }
        bc.close();
    }
}
