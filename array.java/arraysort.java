import java.util.Scanner;
import java.util.Arrays;

public class arraysort{
    public static void main(String[]arg){

        Scanner baji = new Scanner(System.in);
        System.out.println("How many elements should your set have?");
        int numel = baji.nextInt();
        int[] array = new int[numel];

        System.out.println("\nEnter the elements:");

        for(int i = 0; i < array.length; i++){
            array[i] = baji.nextInt();
        }

        System.out.println("\nThis is your array:");
        System.out.println("Array =" + Arrays.toString(array));


        baji.close();


        


    }
}