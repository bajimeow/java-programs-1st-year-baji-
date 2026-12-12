package relationsproject;
import java.util.Scanner;
import java.util.Arrays;

public class cartesian {
    public static void main(String[]args){

        Scanner baji = new Scanner(System.in);

        //GETTING THE ELEMENTS 

        System.out.println("How many elements should set A have?");
        int numA = baji.nextInt();

        int[] setA = new int[numA];

        System.out.println("\nEnter the elements of A");

        for(int i = 0; i < setA.length; i++){
            setA[i] = baji.nextInt();

        }
        System.out.println("\nHow many elements should set B have?");
        int numB = baji.nextInt();

        int[] setB = new int[numB];

        System.out.println("\nEnter the elements of B");

        for(int i = 0; i < setB.length; i++){
            setB[i] = baji.nextInt();
        }

        System.out.println("\nYour sets are:");

        System.out.println("Set A = " + Arrays.toString(setA));
        System.out.println("Set B = " + Arrays.toString(setB));

        //GETTTING THE CARTESIAN PRODUCTS

        System.out.println("\nCartesian Product of: A x B\n");

        for (int i = 0; i < setA.length; i++){
            for (int j = 0; j < setB.length; j++){
                System.out.print("(" + setA[i] + "," + setB[j] + ")");

            }
            System.out.println();
        }

        System.out.println("\nCartesian Product of: B x A\n");

        for (int i = 0; i < setB.length; i++){
            for (int j = 0; j < setA.length; j++){
                System.out.print("(" + setB[i] + "," + setA[j] + ")");

            }
            System.out.println();
        }

        //GETTING THE RELATION WHERE THE ELEMENT OF A MUST DIVIDE THE ELEMENT OF B EVENLY

        System.out.println("This is a set of relation from your set A and B, \nwhere the element of A must divide the element of B evenly ");

        System.out.println("\nRelation R:");

        for (int i = 0; i < setA.length; i++){
            for (int j = 0; j < setB.length; j++){
                if (setB[j] % setA[i] == 0){
                    System.out.println("(" + setA[i] + "," + setB[j] + ")");                 
                }
            }

        }

        baji.close();


    }
    
}
