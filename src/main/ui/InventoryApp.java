package ui;

import model.Inventory;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// Inventory Management Systms console. 
// Note: most code here is referenced from Lab 4 (FlashCardReviewer class) and others from TellerApp
// the use of JSON is referenced from JsonSerialization Demo

@ExcludeFromJacocoGeneratedReport
public class InventoryApp {
    private Inventory inventory;
    private Scanner scanner;
    private boolean isProgramRunning;
    private static final String JSON_STORE = "./data/inventory.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: creates instance of the InventoryApp console ui
    public InventoryApp() {
        init();

        printDivider();
        System.out.println("Welcome to the Inventory Management System!");
        printDivider();

        while (this.isProgramRunning) {
            handleMenu();
        }
    }

    // MODIFIES: this
    // EFFECTS: initializes the application with starting values
    public void init() {
        this.inventory = new Inventory();
        this.scanner = new Scanner(System.in);
        this.isProgramRunning = true;
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }

    // EFFECTS: displays and proceses inputs for the main menu
    public void handleMenu() {
        displayMenu();
        String input = this.scanner.nextLine();
        processCommands(input);
    }

    // EFFECTS: displays list of commands that can be used in the main menu
    public void displayMenu() {
        System.out.println("Please select an option:\n");
        System.out.println("a: Add a new product");
        System.out.println("v: View all products");
        System.out.println("u: Update product quantity");
        System.out.println("r: Remove a product");
        System.out.println("t: View total inventory stats");
        System.out.println("s: Save data");
        System.out.println("l: Load data");
        System.out.println("q: Exit the application");
        printDivider();
    }

    // EFFECTS: proceses the user's input in the main menu
    public void processCommands(String input) {
        printDivider();
        switch (input) {
            case "a":
                addNewProduct();
                break;
            case "v":
                viewAllProducts();
                break;
            case "u":
                updateProductQuantity();
                break;
            case "r":
                removeProduct();
                break;
            case "t":
                viewStatistics();
                break;
            case "l":
                loadInventory();
                break;
            case "s":
                saveInventory();
                break;
            case "q":
                quitApplication();
                break;
            default:
                System.out.println("Invalid option inputed.");
        }
    }

    // MODIFIES: this
    // EFFECTS: adds product to inventory
    // Code here based on TellerApp
    public void addNewProduct() {
        System.out.println("Please enter the product name:");
        String name = this.scanner.nextLine();

        System.out.println("\nPlease enter the initial quantity:");
        int amount = this.scanner.nextInt();
        this.scanner.nextLine();

        inventory.addProduct(name, amount);
        System.out.println("\nNew product successfuly added!");
    }

    // EFFECTS: displays all products in inventory
    public void viewAllProducts() {
        java.util.List<String> products = inventory.viewProducts();

        if (products.isEmpty()) {
            System.out.println("Error: no products in inventory.");
            return;
        }

        System.out.println("You have the following Products in your inventory:");
        for (String product : products) {
            System.out.println(product);
        }
    }

    // MODIFIES: this
    // EFFECTS: updates a products quantity
    // code here is based on TellerApp
    public void updateProductQuantity() {
        System.out.println("Please enter the product name:");
        String name = this.scanner.nextLine();

        System.out.println("\nPlease enter the new quantity:");
        
        int newAmount = this.scanner.nextInt();
        this.scanner.nextLine();

        inventory.updateProduct(name, newAmount);
        System.out.println("\nProduct quantity updated!");
    }

    // MODIFIES: this
    // EFFECTS: removes a product from inventory
    public void removeProduct() {
        System.out.println("Please enter the product name to remove exactly how it is:");
        String name = this.scanner.nextLine();

        inventory.removeProduct(name);
        System.out.println("\nProduct removed!");
    }

    // EFFECTS: displays total number of products and items inventory
    public void viewStatistics() {

        System.out.println("Stats:");
        System.out.println("Total number of products: " + inventory.totalProducts());
        System.out.println("Total items in inventory: " + inventory.totalItems());
    }

    //EFFECTS: save current data 
    public void saveInventory() {
        try {
            jsonWriter.open();
            jsonWriter.write(inventory);
            jsonWriter.close();
            System.out.println("Saved to" + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    //EFFECTS: loads Inventory from a file
    public void loadInventory() {
        try {
            inventory = jsonReader.read();
            System.out.println("Loaded " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: prints closing message and marks the program as not running
    public void quitApplication() {
        System.out.println("Thanks for using the Inventory Management System!");
        System.out.println("Have a good day!");
        this.isProgramRunning = false;
    }

    // EFFECTS: print out a line of dashes that acts as a divider
    private void printDivider() {
        System.out.println("------------------------------------");
    }

    
}