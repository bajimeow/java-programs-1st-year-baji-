package methods;
import java.util.Scanner;

public class gradeEvaluator {

    static String getRemarks (double grade){
        String remark;
        if (grade > 100 || grade < 0){
            remark = "Invalid Grade";
        }else if (grade >= 90 && grade <= 100){
            remark = "Excellent";
        }else if (grade >= 85 && grade <= 89){
            remark = "Very Good";
        }else if (grade >= 80 && grade <= 84){
            remark = "Good";
        }else if (grade >= 75 && grade <= 79){
            remark = "Barely Passed";
        }else{ 
            remark = "Failed";
        }
        return remark;
    }


    public static void main(String[]args){

        Scanner baji = new Scanner(System.in);

        System.out.print("Enter your grade: ");
        double grade = baji.nextDouble();

        System.out.println("\nYour Remarks: " + getRemarks(grade));




    }
    
}
