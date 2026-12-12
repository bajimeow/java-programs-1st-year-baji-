package relationsproject;
import java.util.Scanner;
import java.util.Arrays;

public class revisedchecker {
    public static void main(String[]args){


        Scanner baji = new Scanner (System.in);


        //GETTING THE ELEMENTS

        System.out.println("How many elements should you set have?");
        int numset = baji.nextInt();

        System.out.println("\nGive the elements.");

        int[] setA = new int[numset];

        for(int x = 0; x < setA.length; x++){
            setA[x] = baji.nextInt();
        }

        System.out.println("\nThis is your set:");
        System.out.println("Set A = " + Arrays.toString(setA));


        //CHOOSING WHAT KIND OF RELATION TO GENERATE

        System.out.println("\nChoose / enter the number of your desired condition for your relation set.");

        System.out.println("\n[1]   x < y");
        System.out.println("[2]   x > y");
        System.out.println("[3]   x == y");
        System.out.println("[4]   x divides y");
        System.out.println("[5]   x + y is even");
        System.out.println("[6]   x + y is odd");
        System.out.println("[7]   x and y have the same parity");
        System.out.println("[8]   x <= y");
        System.out.println("[9]   x >= y");

        int choice = baji.nextInt();


        //GENERATES THE RELATION SET BASED ON CHOICE

        boolean[][] relation = new boolean[numset][numset];

        switch(choice){
            case 1: // x < y
                for (int i = 0; i < setA.length; i++) {
                    for (int j = 0; j < setA.length; j++) {
                        int x = setA[i];
                        int y = setA[j];
                        if (x < y) {
                            relation[i][j] = true;
                        }
                    }
                }
            break;

            case 2: // x > y
                for (int i = 0; i < setA.length; i++) {
                    for (int j = 0; j < setA.length; j++) {
                        int x = setA[i];
                        int y = setA[j];
                        if (x > y) {
                            relation[i][j] = true;
                        }
                    }
                }
            break;

            case 3: // x == y
                for (int i = 0; i < setA.length; i++) {
                    for (int j = 0; j < setA.length; j++) {
                        if (setA[i] == setA[j]) {
                            relation[i][j] = true;
                        }
                    }
                }
            break;

            case 4: //x divides y
                for (int i = 0; i < setA.length; i++) {
                    for (int j = 0; j < setA.length; j++) {
                        int x = setA[i];
                        int y = setA[j];
                        if (x != 0 && y % x == 0) {
                                relation[i][j] = true;
                        }
                    }
                }
            break;

            case 5: // x + y is even
                for (int i = 0; i < setA.length; i++) {
                    for (int j = 0; j < setA.length; j++) {
                        int x = setA[i];
                        int y = setA[j];
                        if ((x + y) % 2 == 0) {
                            relation[i][j] = true;
                        }
                    }
                }
            break;    

            case 6: // x + y is odd
                for (int i = 0; i < setA.length; i++) {
                    for (int j = 0; j < setA.length; j++) {
                        int x = setA[i];
                        int y = setA[j];
                        if ((x + y) % 2 != 0) {
                            relation[i][j] = true;
                        }
                    }
                }
            break;

            case 7: // x and y have the same parity (both either even or odd)
                for (int i = 0; i < setA.length; i++) {
                    for (int j = 0; j < setA.length; j++) {
                        int x = setA[i];
                        int y = setA[j];
                        if (x % 2 == y % 2) {
                            relation[i][j] = true;
                        }
                    }
                }
            break;

            case 8: // x <= y
                for (int i = 0; i < setA.length; i++) {
                    for (int j = 0; j < setA.length; j++) {
                        int x = setA[i];
                        int y = setA[j];
                        if (x <= y) {
                                relation[i][j] = true;
                        }
                    }
                }
                break;
    
            case 9: // x >= y
                for (int i = 0; i < setA.length; i++) {
                    for (int j = 0; j < setA.length; j++) {
                        int x = setA[i];
                        int y = setA[j];
                        if (x >= y) {
                            relation[i][j] = true;
                        }
                    }
                }
            break;
                
        
        }


        System.out.println("\n===GENERATED RELATION===");

        int pairCount = 0;
        System.out.print("\nR = ");

        for(int i = 0; i < setA.length; i++){
            for(int j = 0; j < setA.length; j++){
                if(relation[i][j]){
                    System.out.print("(" + setA[i] + "," + setA[j] + ") ");
                    pairCount++;
                }
            }
        }

        System.out.println("\n\nTotal ordered pairs: " + pairCount);


        //RELATION PROPERTY CHECKER

        System.out.println("\n===RELATION PROPERTY CHECKER===");

        boolean reflexive = true;
        boolean irreflexive = true;
        boolean symmetric = true;
        boolean asymmetric = true;
        boolean antisymmetric = true;
        boolean transitive = true;
        boolean intransitive = true;


        //CHECK IF REFLEXIVE OR IRREFLEXIVE

        for (int i = 0; i < setA.length; i++){
            if(!relation[i][i]){
                reflexive = false;
            }
            if(relation[i][i]){
                irreflexive = false;
            }
        }

        

        //CHECK IF SYMMETRIC, ASYMMETRIC, OR ANTISYMMETRIC

        for (int i = 0; i < setA.length; i++){
            for(int j = 0; j < setA.length; j++){
                if(relation[i][j] && !relation[j][i]){
                    symmetric = false;
                }
                if(relation[i][j] && relation[j][i]){
                    asymmetric = false;
                }
                if(i != j && relation[i][j] && relation[j][i]){
                    antisymmetric = false;
                }
            }
        }



        //CHECK IF TRANSITIVE OR INTRANSITIVE

        for (int i = 0; i < relation.length; i++) {
            for (int j = 0; j < relation.length; j++) {
                for (int k = 0; k < relation.length; k++) {
                    if (relation[i][j] && relation[j][k]) {
                        if (!relation[i][k]) {
                            transitive = false;
                        }
                        if (relation[i][k]) {
                            intransitive = false;
                        }
                    }
                }
            }
        }


        //CHECK IF EQUIVALENCE

        boolean equivalence = false;

        if(reflexive && symmetric && transitive){
            equivalence = true;
        }


        //DISPLAYS WHETHER THE PROPERTY EXISTS

        if(reflexive){
            System.out.println("\nReflexive: YES");
        }else{
            System.out.println("\nReflexive: NO");
        }

        if(irreflexive){
            System.out.println("Irreflexive: YES");
        }else{
            System.out.println("Irreflexive: NO");
        }

        if(symmetric){
            System.out.println("Symmetric: YES");
        }else{
            System.out.println("Symmetric: NO");
        }

        if(asymmetric){
            System.out.println("Asymmetric: YES");
        }else{
            System.out.println("Asymmetric: NO");
        }

        if(antisymmetric){
            System.out.println("Antisymmetric: YES");
        }else{
            System.out.println("Antisymmetric: NO");
        }

        if(transitive){
            System.out.println("Transitive: YES");
        }else{
            System.out.println("Transitive: NO");
        }

        if(intransitive){
            System.out.println("Intransitive: YES");
        }else{
            System.out.println("Intransitive: NO");
        }

        if(equivalence){
            System.out.println("Equivalence: YES");
        }else{
            System.out.println("Equivalence: NO");
        }


    }
}

