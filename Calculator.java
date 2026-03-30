
import java.util.Scanner;

public class Practice {

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Enter the first number : ");
        int num1 = input.nextInt();
        System.out.println("Enter the second number : ");
        int num2 = input.nextInt();
        System.out.println("Choose an arithmetic operation (+ , - , * , /)");
        char op = input.next().charAt(0);
        char plus = '+' , minus = '-' , multi = '*' , divide = '/';
        if (op == plus) {
            int result1 = num1 + num2;
            System.out.println("The result is " + result1);
        }
        else if (op == minus) {
            int result2 = num1 - num2;
            System.out.println("The result is " + result2);
        }
        else if (op == multi) {
            int result3 = num1 * num2;
            System.out.println("The result is " + result3);
        }
        else if (op == divide) {
            int result4 = num1/num2;
            System.out.println("The result is " + result4);
        }
        }
     
       
    }

