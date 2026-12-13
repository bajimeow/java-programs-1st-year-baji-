package methods;

public class salesRecordingSystem {

    // methods for remarks 

    static String getStockRemarks (int remainingStock){
        String remarks;
        if (remainingStock > 6){
            remarks = "High Level Stocks";
        } else if (remainingStock <= 5 && remainingStock >= 3){
            remarks = "Medium Level Stocks";
        } else {
            remarks = "Low Level Stocks";
        }
        return remarks;
    }


    public static void main(String[] args) {

        // initializing...

        String[] products = {"Apple", "Grapes", "Banana", "Watermelon", "Lychee"};
        double[] prices = {10, 50.35, 20, 100, 85.75};
        int[] stocks = {30, 100, 70, 35, 80};
        int[] quantitySold = {25, 98, 67, 15, 60};

        // for loop for the display

        System.out.println("================================================================================================================");
        System.out.println("                                                SALES RECORDS                                                   ");
        System.out.println("================================================================================================================");

        System.out.printf("| %-10s | %-10s | %-10s | %-10s | %-12s | %-10s | %-20s |%n" , "PRODUCT", "PRICE", "STOCK", "QUANTITY SOLD", "TOTAL SALES", "REMAINING STOCK", "STOCK REMARKS");

        int remainingStock;
        double totalSold;

        for (int i = 0; i < products.length; i++){
            remainingStock = stocks[i] - quantitySold[i];
            totalSold = quantitySold[i] * prices[i];
            System.out.printf("| %-10s | %-10f | %-10d | %-13d | %-12f | %-15d | %-20s |%n" , products[i], prices[i], stocks[i], quantitySold[i], totalSold, remainingStock, getStockRemarks(remainingStock));
        }



    }
}
