package com.pluralsight;


import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class StoreApp {
    public static void main(String[] args) {
        ArrayList<Product> inventory = displayProducts();

        Scanner scanner = new Scanner(System.in);

    }

    public static ArrayList<Product> displayProducts() {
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

            for (Product p : inventory) {
                System.out.printf("id: %s %s - Price: $%.2f - department: %s%n",
                        p.getId(), p.getName(), p.getPrice(), p.getDepartment());
            }
            buffReader.close();
        } catch (IOException e) {
            System.err.println("File not available!");
        }
        return inventory;
    }
}
