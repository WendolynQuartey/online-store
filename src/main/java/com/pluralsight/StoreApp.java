package com.pluralsight;


import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class StoreApp {

    public static ArrayList<Product> inventory = storeProducts();
    public static HashMap<String,Product> cart = new HashMap<String,Product>();
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
       mainMenu();
    }

    public static ArrayList<Product> storeProducts() {
        ArrayList<Product> inventory = new ArrayList<Product>();
        try {
            BufferedReader buffReader = new BufferedReader(new FileReader("src/main/resources/products.csv"));

            buffReader.readLine();
            String readLine;
            while((readLine = buffReader.readLine()) != null){
                String[] productInfo = readLine.split("\\|");
                Product newProduct = new Product(
                        productInfo[0],
                        productInfo[1],
                        Double.parseDouble(productInfo[2]),
                        productInfo[3]
                );
                inventory.add(newProduct);
            }
            buffReader.close();
        } catch (IOException e) {
            System.err.println("File not available!");
        }
        return inventory;
    }

    public static void mainMenu(){
        System.out.print("""
                =====HOME=====
                1-Display Products
                2-Display Cart
                3-Exit App
                What would you like to do? """);

        int userChoice = scanner.nextInt();

        switch (userChoice){
            case 1:
                for (Product p : inventory) {
                    p.displayProduct();
                }
                System.out.print("""
                =====PRODUCTS=====
                1-Search
                2-Add to cart
                3-Go Back
                What would you like to do?
                """);
                int screenChoice = scanner.nextInt();

                scanner.nextLine();
                productsMenu(screenChoice);
                break;
            case 2:
                System.out.print("=====YOUR CART=====");
                if (cart.isEmpty()){
                    System.out.println("Your cart is empty!");
                    break;
                }
                else {
                    for (Product p : cart.values()) {
                        p.displayProduct();
                    }
                }
                break;
            case 3:
                break;
            default:
                System.out.println("This is not an option!");
                break;
        }
    }

    public static void productsMenu(int userChoice){
        switch (userChoice){
            case 1:
                filterProducts();
                break;
            case 2:
                System.out.println("What is the SKU of the item you want to add to your cart? ");
                String addedItemId = scanner.nextLine();

                for (Product p : inventory) {
                     if (p.getId().equalsIgnoreCase(addedItemId)){
                         p.displayProduct();
                         cart.put(p.getId(), p);
                         System.out.println(p.getName() + " has successfully been added to your cart");
                         break;
                     }
                }
                break;
            case 3:
                break;
            default:
                System.out.println("This is not an option!");
                break;
        }
    }

    public static void filterProducts(){
        System.out.println("=====SEARCH=====");

        System.out.print("\nHow would you like to search? (Product Name/Price/Department? ");
        String searchCategory = scanner.nextLine();

        System.out.print("\nWhat " + searchCategory + " are you searching for? ");
        String searchChoice = scanner.nextLine();

        String upperCaseSearch = searchChoice.toUpperCase();
        for (Product tempProduct : inventory) {
            if (tempProduct.getDepartment().toUpperCase().contains(upperCaseSearch)) {
                tempProduct.displayProduct();
            } else if (tempProduct.getName().toUpperCase().contains(upperCaseSearch)) {
                tempProduct.displayProduct();
            } else if (searchChoice.contains(".")){
                if (tempProduct.getPrice() == (Double.parseDouble(searchChoice))) {
                    tempProduct.displayProduct();
                }
            }
        }
    }

}
