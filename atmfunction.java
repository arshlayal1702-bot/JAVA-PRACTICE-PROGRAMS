import java.util.Scanner;
public class atmfunction {
    void atm(int balance){
        Scanner sc = new Scanner(System.in);
        int atm;
        do {
            System.out.println("enter C to check the balance");
            System.out.println("enter W to withdraw the amount");
            System.out.println("enter D to deposit the amount");
            System.out.println("enter E to exit the atm");
            atm = sc.next().charAt(0); 
            switch(atm){
                
                case 'c':
                    System.out.println("The Balance is "+balance);
                    break;
    
                case 'C':
                    System.out.println("The Balance is "+balance);
                    break;
    
                case 'w':
                    System.out.print("Enter the amount = ");
                    int withdraw =  sc.nextInt();
                    if (balance>=withdraw) {
                        balance = balance - withdraw;
                        System.out.println("Withdraw Successfully :");
                        System.out.println("Balance left = "+(balance));
                    }
                    else{
                        System.out.println("Insuffuicient Balance :");
                    }
                    break;
                    
                    case 'W':
                        System.out.print("Enter the amount = ");
                        withdraw =  sc.nextInt();
                        if (balance>withdraw) {
                            balance = balance - withdraw;
                            System.out.println("Withdraw Successfully :");
                            System.out.println("Balance left = "+balance );
                        }
                        else{
                            System.out.println("Insuffuicient Balance :");
                        }
                        break;
                        
                        case 'd':
                            System.out.print("Enter the Deposit amount = ");
                            int deposit = sc.nextInt();
                            balance = balance + deposit;
                            System.out.println("Deposit Successfully :");
                            System.out.print("Amount added = "+deposit);
                            System.out.print("Total Balance = "+balance);
                            break;
                            
                            case 'D':
                                System.out.print("Enter the Deposit amount = ");
                                deposit = sc.nextInt();
                                balance = balance + deposit;
                    System.out.println("Deposit Successfully :");
                    System.out.print("Amount added = "+deposit);
                    System.out.print("Total Balance = "+balance);
                    break;
                
                case 'e':
                    System.out.println("EXIT :");
                    break;
    
                    case 'E':
                        System.out.println("EXIT :");
                        break;

                    default:
                            System.out.println("Invalid option! Please try again.");
                            break;    
                }

                
                
            } while (atm!='e' && atm!= 'E');
            
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        atmfunction af = new atmfunction();
        af.atm(99999999);
        
    }
}
