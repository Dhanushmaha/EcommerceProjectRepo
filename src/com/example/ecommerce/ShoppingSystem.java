package com.example.ecommerce;

import java.util.Scanner;

public class ShoppingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter Customer ID: ");
        String cid = scanner.nextLine();
        System.out.print("Enter Customer Name: ");
        String cname = scanner.nextLine();
        Customer customer = new Customer(cid, cname);

        Product p1 = new Product("P101", "Laptop", 55000);
        Product p2 = new Product("P102", "Smartphone", 25000);
        Product p3 = new Product("P103", "Headphones", 2000);

        int choice;
        do {
            System.out.println("\n--- Shopping Menu ---");
            System.out.println("1. Show Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. Remove Product from Cart");
            System.out.println("4. Show Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    p1.showDetails();
                    p2.showDetails();
                    p3.showDetails();
                    break;

                case 2:
                    System.out.print("Enter Product ID to add: ");
                    String addId = scanner.nextLine();
                    if (addId.equals(p1.getId())) customer.getCart().addProduct(p1);
                    else if (addId.equals(p2.getId())) customer.getCart().addProduct(p2);
                    else if (addId.equals(p3.getId())) customer.getCart().addProduct(p3);
                    else System.out.println("Invalid Product ID.");
                    break;

                case 3:
                    System.out.print("Enter Product ID to remove: ");
                    String removeId = scanner.nextLine();
                    customer.getCart().removeProduct(removeId);
                    break;

                case 4:
                    customer.getCart().showCart();
                    break;

                case 5:
                    double total = customer.getCart().calculateTotal();
                    System.out.println("Total Bill: " + total);
                    System.out.println("Checkout successful. Thank you for shopping!");
                    break;

                case 6:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        scanner.close();
    }
}
