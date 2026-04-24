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
        System.out.print("""
                =====HOME=====
                1-Display Products
                2-Display Cart
                3-Exit App
                What would you like to do? """);

        int userChoice = scanner.nextInt();

        choiceScreen(userChoice);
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

    public static void choiceScreen(int userChoice){
        switch (userChoice){
            case 1:
                for (Product p : inventory) {
                    System.out.printf("id: %s %s - Price: $%.2f - department: %s%n",
                            p.getId(), p.getName(), p.getPrice(), p.getDepartment());
                }
//                System.out.print("""
//                =====PRODUCTS=====
//                1-Search
//                2-Add to cart
//                3-Go Back
//                What would you like to do?
//                """);
                break;
            case 2:
                if (cart.isEmpty()){
                    System.out.println("Your cart is empty!");
                    break;
                }
                else {

                    for (Product p : cart.values()) {
                        System.out.printf("id: %s %s - Price: $%.2f - department: %s%n",
                                p.getId(), p.getName(), p.getPrice(), p.getDepartment());
                    }
                }
                break;
            case 3:
                break;
            default:
                System.out.println("This is not an option!");
        }
    }

}
