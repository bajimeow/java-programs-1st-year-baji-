package methods;
import java.util.Scanner;

public class simpleCalcu {

    static double calculateSum(double num1, double num2){
        double sum = num1 + num2;
        return sum;
    }
    public static void main (String[]args){

        Scanner baji = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double num1 = baji.nextDouble();
        System.out.print("Enter the second number: ");
        double num2 = baji.nextDouble();

        System.out.println("\nThe sum is: " + calculateSum(num1, num2));
    
    }
    
}
