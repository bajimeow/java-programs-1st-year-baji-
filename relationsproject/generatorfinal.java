package relationsproject;
import java.util.Scanner;
import java.util.Arrays;

public class generatorfinal {
    public static void main(String[]args){

        Scanner baji =new Scanner(System.in);


        //GETTING THE ELEMENTS

        System.out.println("How many elements should you set have?");
        int n = baji.nextInt();

        System.out.println("\nGive the elements.");

        int[] setA = new int[n];

        for(int x = 0; x < setA.length; x++){
            setA[x] = baji.nextInt();
        }

        System.out.println("\nThis is your set:");
        System.out.println("Set A = " + Arrays.toString(setA));


        //CHOOSE A PROPERTY

        System.out.println("\nChoose / enter the number of your desired property.");

        System.out.println("\n[1] Reflexive");
        System.out.println("[2] Irreflexive");
        System.out.println("[3] Symmetric");
        System.out.println("[4] Antisymmetric");
        System.out.println("[5] Asymmetric");
        System.out.println("[6] Transitive");
        System.out.println("[7] Intransitive");
        System.out.println("[8] Equivalence");

        System.out.println("\nYour choice: ");
        int choice = baji.nextInt();


        // GENERATES RELATION BASED ON CHOICE

        boolean[][] relation = new boolean[n][n];

        
        switch (choice) {
            case 1: // REFLEXIVE
                for (int i = 0; i < n; i++){
                    relation[i][i] = true;
                }
                break;

            case 2: // IRREFLEXIVE
                for (int i = 0; i < n; i++){
                    for (int j = 0; j < n; j++){
                        if (i != j) {
                            relation[i][j] = true;
                        }
                    }
                }
                break;

            case 3: // SYMMETRIC
                for (int i = 0; i < n; i++){
                    for (int j = 0; j < n; j++){
                        relation[i][j] = true;
                    }
                }
                break;

            case 4: // ANTISYMMETRIC
                for (int i = 0; i < n; i++){
                    relation[i][i] = true;
                }
                for (int i = 0; i < n; i++){
                    for (int j = i + 1; j < n; j++){
                        relation[i][j] = true;
                    }
                }
                break;
            

            case 5: // ASYMMETRIC
                for (int i = 0; i < n; i++){
                    for (int j = i + 1; j < n; j++){
                        relation[i][j] = true;
                    }
                }
                break;

            case 6: // TRANSITIVE
                 for (int i = 0; i < n; i++){
                    relation[i][i] = true;
                }
                for (int i = 0; i < n; i++) {
                    for (int j = i + 1; j < n; j++){
                        relation[i][j] = true;
                    }
                }
                break;
                

            case 7: // INTRANSITIVE
                for (int i = 0; i < n; i++){
                    int j = (i + 1) % n;
                    relation[i][j] = true;   
                }
                break;

            case 8: // EQUIVALENCE
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++){
                        relation[i][j] = true;
                    }
                }
                break;

            default:
                System.out.println("Invalid choice.");
                return;
        }


        //DISPLAYS THE GENERATED RELATION

        System.out.println("\n===GENERATED RELATION===");

        int pairCount = 0;
        System.out.print("\nR = ");

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(relation[i][j]){
                    System.out.print("(" + setA[i] + "," + setA[j] + ") ");
                    pairCount++;
                }
            }
        }

        System.out.println("\n\nTotal ordered pairs: " + pairCount);


        //DISPLAYS DOMAIN AND RANGE

        System.out.println("\nThis is the domain and range of your relation set:");

        System.out.print("\nDomain = { ");

        for(int i = 0; i < n; i++){
            boolean found = false;
            for(int j = 0; j < n; j++){
                if(relation[i][j]){
                    found = true;
                }
            }
            if(found){
                System.out.print(setA[i] + " ");
            }
        }
        System.out.println("}");

        System.out.print("Range = { ");

        for(int j = 0; j < n; j++){
            boolean found = false;
            for(int i = 0; i < n; i++){
                if(relation[i][j]){
                    found = true;
                }
            }
            if(found){
                System.out.print(setA[j] + " ");
            }
        }
        System.out.println("}");



    }
    
}
