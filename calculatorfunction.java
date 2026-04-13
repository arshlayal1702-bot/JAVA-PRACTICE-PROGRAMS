// Q44.CALCULATOR AND ATM IN FUNCTION 

//Arguments without return

import java.util.Scanner;
public class calculatorfunction {
    Scanner sc = new Scanner(System.in);
    void calculator(float a, float b){
        System.out.println("Enter + for addition = ");
        System.out.println("Enter - for Subtraction = ");
        System.out.println("Enter * for multiplication = ");
        System.out.println("Enter / for division = ");
        char calculator = sc.next().charAt(0);
        switch (calculator) {
            case '+':
                System.out.print("The addition is "+(a+b));
                break;
                
                case '-':
                    System.out.print("The subtraction is "+(a-b));
                    break;
                    
                    case '*':
                        System.out.print("The multiplication is "+(a*b));
                        break;
                        
                        case '/':
                            if (b==0) {
                                System.out.print("zero can't be divided");
                            }

                            else{
                                System.out.print("The division is "+(a/b));
                                break;
                            }
                            
                                default:
                                    System.out.print("You have entered the wrong ");
                                    break;
            }
            
        };

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            calculatorfunction caf = new calculatorfunction();
            System.out.print("enter number 1 = ");
            float num1 = sc.nextFloat();
            System.out.print("enter number 2 = ");
            float num2 = sc.nextFloat();
            caf.calculator(num1, num2);
            
            
        
    }
}
