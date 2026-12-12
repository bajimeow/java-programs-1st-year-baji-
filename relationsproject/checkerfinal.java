package relationsproject;
import java.util.Scanner;
import java.util.Arrays;

public class checkerfinal{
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


        //GETTING THE RELATION FROM THE GIVEN ELEMENTS

        System.out.println("\nHow many pairs will you put in your relations set?");
        int relnum = baji.nextInt();

        System.out.println("\nCreate pairs from those elements you gave.");
        int[][] relation = new int[relnum][2];

        for(int x = 0; x < relation.length; x++){
            System.out.print("Enter pair number " + (x+1) + ":");
            for(int y = 0; y < 2; y++){
                relation[x][y] = baji.nextInt();
            }
        }

        
        //DISPLAYING THE RELATION SET

        System.out.println("\nYour relation set:");
        System.out.println("Relation = " + Arrays.deepToString(relation));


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
        for(int i = 0; i < setA.length; i++){
            boolean found = false;
            for(int j = 0; j < relation.length; j++){
                if (setA[i] == relation[j][0] && setA[i] == relation[j][1]){
                    found = true;
                }
            }
            if (!found){
                reflexive = false;
            }
            if (found){
                irreflexive =false;
            }
        }


        //CHECK IF SYMMETRIC, ASYMMETRIC, OR ANTISYMMETRIC

        for(int i = 0; i < relation.length; i++){
            boolean reverseFound = false;
            for(int j = 0; j < relation.length; j++){
                if(relation[i][0] == relation[j][1] && relation [i][1] == relation[j][0]){
                    reverseFound = true;
                }
            }
            if(!reverseFound){
                symmetric = false;
            } 
            if(reverseFound){
                asymmetric = false;
            }
            if(reverseFound && relation[i][0] != relation[i][1]){
                antisymmetric = false;
            }
        }


        //CHECK IF TRANSITIVE OR INTRANSITIVE

        for (int i = 0; i < relation.length; i++) {
            for (int j = 0; j < relation.length; j++) {
                if (relation[i][1] == relation[j][0]) {
                     boolean shortcutFound = false;
                    for (int k = 0; k < relation.length; k++) {
                        if (relation[i][0] == relation[k][0] && relation[j][1] == relation[k][1]){
                            shortcutFound = true;
                        }
                    }
                    if (!shortcutFound) {
                        transitive = false;
                    }
                    if (shortcutFound) {
                        intransitive = false;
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


        //DISPLAYING THE DOMAIN AND RANGE

        System.out.println("These are the domain and range of your relation set:");

        int[] domain = new int[relation.length];
        int[] range = new int[relation.length];

        for(int i = 0; i < relation.length; i++){
            domain[i] = relation[i][0];
        }

        for(int j = 0; j < relation.length; j++){
            range[j] = relation[j][1];
        }

        System.out.println("\nDomain: " + Arrays.toString(domain));
        System.out.println("Range: " + Arrays.toString(range));



    }
}
