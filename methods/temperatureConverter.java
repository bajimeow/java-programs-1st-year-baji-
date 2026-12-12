package methods;
import java.util.Scanner;

public class temperatureConverter{

    static double convertToFahrenheit(double temp){
        double fahr = (temp * 1.8) + 32;
        return fahr;
    }

    public static void main (String[]args){

        Scanner baji = new Scanner(System.in);

        System.out.println("=====================");
        System.out.println("TEMPERATURE CONVERTER");
        System.out.println("=====================");

        System.out.print("\nEnter the temperature in Celsius: ");
        double temp = baji.nextDouble();

        System.out.println("\nTemperature in Fahrenheit: " + convertToFahrenheit(temp));



        


    }
}