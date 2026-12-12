package methods;
import java.util.Scanner;

public class numberArrayAnalyzer {


    static int getSumArray (int[] nums){

        int sum = 0;

        for (int i = 0; i < nums.length; i++){
            sum += nums[i];
        }
        return sum;
    }


    static double getAverageArray (int[] nums){

        int sum = 0;
        double ave;

        for (int i = 0; i < nums.length; i++){
            sum += nums[i];
        }

        ave = sum / nums.length;
        return ave;
    }


    static int getLargestArray (int[] nums){

        int largest = nums[0];

        for(int i = 0; i < nums.length; i++){
            if (nums[i] > largest){
                largest = nums[i];
            }
        }
        return largest;
    }



    public static void main (String [] args){

        Scanner baji= new Scanner (System.in);
        int[] nums = new int[5];

        System.out.println("Enter 5 numbers for your array: ");

        for(int i = 0; i < nums.length; i++){
            System.out.print("Enter number " + (i+1) + ": ");
            nums[i] = baji.nextInt();
        }

        System.out.println("\n----- RESULTS -----");
        System.out.println("Sum: " + getSumArray(nums));
        System.out.println("Average: " + getAverageArray(nums));
        System.out.println("Largest: " + getLargestArray(nums));

    }
    
}
