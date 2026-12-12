package methods;
import java.util.Scanner;

public class numberAnalyzer {

    static String checkEvenOdd (int num){
        String result;
        if (num % 2 == 0){
            result = "Even";
        } else {
            result = "Odd";
        }
        return result;
    }


    public static void main (String [] args){

        Scanner baji = new Scanner(System.in);

        while(true){
            System.out.print("Enter a positive number: ");
            int num = baji.nextInt();
            baji.nextLine();


            System.out.print("\nResult: " + checkEvenOdd(num));

            System.out.print("\n\nWould you like to check another number? (Y/N): ");
            String ans = baji.nextLine();

            if (ans.equalsIgnoreCase("Y")){
                System.out.println();
                continue;
            } else {
                System.out.println("\nGoodbye.");
                break;
            }

        }
        
    }
    
}
