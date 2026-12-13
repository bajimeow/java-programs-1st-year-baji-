package methods;
import java.util.Scanner;

public class gradeRecordingSystem{


    static String getRemarks(int grades){
            String remarks;
            if (grades > 100 || grades < 0){
                remarks = "Invalid Grade";
            } else if (grades >= 90 && grades <= 100){
                remarks = "Excellent"; 
            } else if (grades >= 85 && grades <= 89){
                remarks = "Very Good";
            } else if (grades >= 80 && grades <= 84){
                remarks = "Good";
            } else if (grades >= 70 && grades <= 75){
                remarks = "Try Harder";
            } else { 
                remarks = "Failed";
            } 
            return remarks;
        }

  

    public static double getAverage(int grades[]){
        int sum = 0;
        double average = 0;
        for(int i = 0; i < 6; i++){
            sum += grades[i];
            average = sum / 6;
        }
        return average;
    }

    Scanner baji = new Scanner (System.in);

    
    public static void main(String[]args){

        String[] names = {"Ana", "Bela", "Cianne", "Diana", "EJ"};
        int[] grades = {60, 84, 70, 90, 85, 95};

        System.out.println("==============================");
        System.out.println("        GRADE RECORDS         ");
        System.out.println("==============================");

        System.out.println("\n-----------------------------------------------------");
        System.out.printf("| %-10s | %-10s | %-10s | %-10s |%n" , "NAME", "GRADE", "AVERAGE", "REMARKS");
        System.out.println("-----------------------------------------------------");

        for (int i = 0; i < 6; i++){
            int grade = grades[i];
            System.out.printf("| %-10s | %-10s | %-10s | %-10s |%n" , names[i], grade, getAverage(grades), getRemarks(grade));
        }
     
        
        

        



        
    }
}