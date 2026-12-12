public class twodarrays{
    public static void main(String[]args){

        int[][] numbers = {
            {10, 20},
            {40, 50},
            {70, 80}
        };

       int sum;

        for(int j = 0; j < 2; j++){
            sum = 0;
            for(int i = 0; i < numbers.length; i++){
                sum += numbers[i][j];
            }
            System.out.println("Sum of column " + (j + 1) + ": " + sum);   
            
        }  
        
    }
    
}
