import java.util.Scanner;
import java.util.Arrays;

public class supplierhub{
    public static void main(String[]args){


        // INITIALIZING...

        //Suppliers

        String[] supplierNames = {
            "Juan's Farm",
            "Fresh Harvest",
            "Green Fields"
        };

        //Locations

        String[] locations = {
            "Naval",
            "Biliran",
            "Caibiran"
        };

        //Delivery days

        int[] deliveryDays = {2, 1, 3, 4};


       // Products

       String[][] products = {
            {"Rice", "Tomato", "Chicken", "Apple"},
            {"Rice", "Potato", "Tomato", "Banana"},
            {"Rice", "Chicken", "Onion", "Orange"}
        };


       // Prices

       double[][] pricesperkg = {
            {55, 40, 180, 30},
            {50, 65, 35, 30},
            {52, 175, 90, 50}
        };


        // Others

        Scanner baji = new Scanner(System.in);

        String answer;
        String role;
        String realpass = "bajikat123098";
        String realname = "bajikat@gmail.com";

        System.out.println("===== SUPPLIERS HUB =====");


        // LOGIN / REGISTER
        System.out.println("\nUser Login / Register");

        System.out.print("\nEnter username: ");
        String username = baji.nextLine();

        System.out.print("Enter password: ");
        String password = baji.nextLine();


        //USER AUTHENTICATION

        System.out.println("\nAuthenticating user...");

        while(!username.equals(realname) || !password.equals(realpass)){
            System.out.println("\nError Login Failed!");

            System.out.print("Enter username: ");
            username = baji.nextLine();

            System.out.print("Enter password: ");
            password = baji.nextLine();
        }

        System.out.println("\nLogin Successful!");


        // CHOOSING USER ROLE

        System.out.println("\nChoose Account Type:");
        System.out.println("[1] Buyer");
        System.out.println("[2] Supplier");

        System.out.print("Enter choice: ");
        role = baji.nextLine();





        // BUYER PROCESS

        //Searching for products

        System.out.println("\n=== WELCOME TO BUYER DASHBOARD ===");

        if (role.equals("1")) {
            System.out.println("\nSearch for products...");

            System.out.print("\nEnter product name: ");
            String search = baji.nextLine();

            int count = 0;

            System.out.println("\nSearching for " + search + "...");

       // Searching suppliers

            int[] matchedSupplier = new int[products.length * products[0].length];
            int[] matchedProduct = new int[products.length * products[0].length];


            for (int i = 0; i < products.length; i++) {
                for (int j = 0; j < products[i].length; j++) {
                    if (products[i][j].equalsIgnoreCase(search)) {
                        count++;

                        matchedSupplier[count - 1] = i;
                        matchedProduct[count - 1] = j;

                        System.out.println("\nMATCH NUMBER: " + count);
                        System.out.println("Supplier: " + supplierNames[i]);
                        System.out.println("Location: " + locations[i]);
                        System.out.println("Product: " + products[i][j]);
                        System.out.println("Price: PHP " + pricesperkg[i][j]);
                        System.out.println("Delivery: " + deliveryDays[i] + " days");
                    }
                }
            }

       // Display nuumber of matches

            System.out.println("\nTotal matching suppliers found: " + count);
 
            if (count == 0) {
                System.out.println("No matching suppliers found.");
            }

        //Selecting supplier
            
            chooseSupplier:
            while(true){
            
            int choice;
            
                if (count > 0) {
                    System.out.print("\nChoose a supplier (Enter match number): ");
                    choice = baji.nextInt();
                    baji.nextLine();

                        while (choice < 1 || choice > count) {
                            System.out.println("\nInvalid choice!");
                            System.out.print("\nChoose a supplier: ");
                            choice = baji.nextInt();
                            baji.nextLine();
                        }
            
            
        // Displaying Selected Supplier

                    int selectedSupplier = matchedSupplier[choice - 1];
                    int selectedProduct = matchedProduct[choice - 1];

                    System.out.println("\n===== SELECTED SUPPLIER =====");
                    System.out.println("Supplier: " + supplierNames[selectedSupplier]);
                    System.out.println("Product: " + products[selectedSupplier][selectedProduct]);
                    System.out.println("Price: PHP " + pricesperkg[selectedSupplier][selectedProduct] + " per kg");
                }

        // Negotiating...

                System.out.println("\nProceed to negotiate.");
                System.out.println("\nNegotiating...");
                System.out.println("\nEnd of negotiation");

        // Partnership confirmation
          
                System.out.println("\nWould you like to proceed with the partnership?");
                String partnership = baji.nextLine();

                if(partnership.equalsIgnoreCase("yes")){
                    System.out.println("\nGood luck with your partnership!");
                    break;
                }
                if(partnership.equalsIgnoreCase("no")){
                    System.out.println("\nWould you like to choose another supplier?");
                    String another = baji.nextLine();
                    if(another.equalsIgnoreCase("yes")){
                        continue chooseSupplier;
                    }
                    if(another.equalsIgnoreCase("no")){
                        System.out.println("Exiting...");
                    }
                }
            }
        }





        // SUPPLIER PROCESS


        //Initializing...

        String name = "Bajikat's Farm";
        String location = "Almeria";
        int deliverydays = 1;
        
        String[][] myProducts = {
            {"Rice", "Apple", "Banana", "Grapes"}
        };
        
        double[][] myPricesperkg = {
            {55, 40, 30, 50}
        };

        int productCount = myProducts[0].length;

        while (true){
    
        System.out.println("\n===== WELCOME TO SUPPLIER DASHBOARD =====");

        System.out.println("\nSupplier main menu:");

        System.out.println("\n[1] View My Products");
        System.out.println("[2] Add a Product");
        System.out.println("[3] Update Product Price");
        System.out.println("[4] Remove a Product");
        System.out.println("[5] Exit");
        System.out.println("[6] Negotiate");

        System.out.print("\nEnter choice: ");
        int supplierChoice = baji.nextInt();
        baji.nextLine();

        //Processes behind the choices

        switch (supplierChoice) {
            case 1:   //viewing my products
                System.out.println("\n===== MY PRODUCTS =====");

                System.out.println("Supplier: " + name);
                System.out.println("Delivery: " + deliverydays + " days");

                if (productCount == 0) {
                    System.out.println("You have no products listed.");
                }

               for (int i = 0; i < productCount; i++) {
                    System.out.println("\nPRODUCT NUMBER: " + (i + 1));
                    System.out.println("Product: " + myProducts[0][i]);
                    System.out.println("Price: PHP " + myPricesperkg[0][i] + " per kg");
                }
            break;

            case 2:   //adding a product
                System.out.println("\n===== ADD A PRODUCT =====");

                System.out.print("Enter product name: ");
                String newProduct = baji.nextLine();

                System.out.print("Enter price per kg: PHP ");
                double newPrice = baji.nextDouble();
                baji.nextLine();

                //increasing array size

                myProducts[0] = Arrays.copyOf(myProducts[0], productCount + 1);
                myPricesperkg[0] = Arrays.copyOf(myPricesperkg[0], productCount + 1);

                // adding the new product

                myProducts[0][productCount] = newProduct;
                myPricesperkg[0][productCount] = newPrice;
                productCount++;

                System.out.println("\nProduct added successfully!");

                System.out.println("\n===== MY UPDATED PRODUCTS =====");

                for (int i = 0; i < productCount; i++) {
                    System.out.println("\nProduct " + (i + 1));
                    System.out.println("Name: " + myProducts[0][i]);
                    System.out.println("Price: PHP " + myPricesperkg[0][i] + " per kg");
                }
            break;

            case 3: //updating product price
            System.out.println("\n===== UPDATE PRODUCT PRICE =====");

                if (productCount == 0) {
                    System.out.println("You have no products to update.");
                    break;
                }

                for (int i = 0; i < productCount; i++) {
                    System.out.println("[" + (i + 1) + "] " + myProducts[0][i] + " - PHP " + myPricesperkg[0][i]);
                }

                System.out.print("\nChoose product number: ");
                int updateChoice = baji.nextInt();
                baji.nextLine();

                if (updateChoice >= 1 && updateChoice <= productCount) {
                    System.out.print("Enter new price: PHP ");
                    double updatedPrice = baji.nextDouble();
                    baji.nextLine();
                    myPricesperkg[0][updateChoice - 1] = updatedPrice;
                    System.out.println("\nProduct price updated successfully!");

                } else {
                    System.out.println("\nInvalid product number!");
                }

                System.out.println("\n===== MY UPDATED PRICES =====");

                for (int i = 0; i < productCount; i++) {
                    System.out.println("\nProduct " + (i + 1));
                    System.out.println("Name: " + myProducts[0][i]);
                    System.out.println("Price: PHP " + myPricesperkg[0][i] + " per kg");
                }
            break;

            case 4: //removing a product
                System.out.println("\n===== REMOVE A PRODUCT =====");

                if (productCount == 0) {
                    System.out.println("You have no products to remove.");
                    break;
                }

                for (int i = 0; i < productCount; i++) {
                    System.out.println("[" + (i + 1) + "] " + myProducts[0][i]);
                }

                System.out.print("\nChoose product number to remove: ");
                int removeChoice = baji.nextInt();
                baji.nextLine();

                if (removeChoice >= 1 && removeChoice <= productCount) {
                    int index = removeChoice - 1;

                // shifting the elements (products) to left

                    for (int i = index; i < productCount - 1; i++) {
                        myProducts[0][i] = myProducts[0][i + 1];
                        myPricesperkg[0][i] = myPricesperkg[0][i + 1];
                    }

                // decreasing array size

                    productCount--;

                    myProducts[0] = Arrays.copyOf(myProducts[0], productCount);
                    myPricesperkg[0] = Arrays.copyOf(myPricesperkg[0], productCount);

                    System.out.println("\nProduct removed successfully!");

                } else {
                    System.out.println("\nInvalid product number!");
                }

                System.out.println("\n===== MY UPDATED PRODUCTS =====");

                for (int i = 0; i < productCount; i++) {
                    System.out.println("\nProduct " + (i + 1));
                    System.out.println("Name: " + myProducts[0][i]);
                    System.out.println("Price: PHP " + myPricesperkg[0][i] + " per kg");
                }
            break;

            case 5:

                System.out.println("\nExiting supplier dashboard...");
                System.out.println("Thank you for using Suppliers Hub!");
            break;

            case 6: //negotiation
                System.out.println("\n===== NEGOTIATION =====");
                System.out.println("\nNegotiating...");
                System.out.println("\nWould you like to proceed with the partnership?");
                String partnershipChoice = baji.nextLine();
                if(partnershipChoice.equalsIgnoreCase("yes")){
                    System.out.println("\nGoodluck with your partnership!");
                    break;
                }
                if(partnershipChoice.equalsIgnoreCase("no")){
                    System.out.println("How sad, try again next time.");
                } 
            break;

            default:
                System.out.println("\nInvalid choice!");
            break;

        }
            if (supplierChoice == 5) {
                break;
            }
        }
    }
}





    
