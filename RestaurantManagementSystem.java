
package com_RestaurantManagementSystem;

import java.util.Scanner;

public class RestaurantManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int ch;

        String foodItem = "";
        int quantity = 0;
        int price = 0;
        int amount = 0;

        double totalBill = 0;
        double discount = 0;
        double finalPrice = 0;

        // Array concept added
        String[] foodItems = new String[10];
        int[] quantities = new int[10];
        int[] prices = new int[10];

        int count = 0;

        do {

            System.out.println("========== RESTAURANT MANAGEMENT SYSTEM ==========");

            System.out.println("press 1  Display Food Menu");
            System.out.println("press 2  Place Food Order");
            System.out.println("press 3  Calculate Total Bill");
            System.out.println("press 4  Apply Discount");
            System.out.println("press 5  Cancel Order");
            System.out.println("press 6  Exit");

            System.out.print("Enter your choice: ");
            ch = sc.nextInt();

            switch (ch) {

            case 1:

                System.out.println("========== FOOD MENU ==========");

                System.out.println("1. Pizza       - Rs.150"
                        + "\n2. Burger      - Rs.100"
                        + "\n3. Sandwich    - Rs.80"
                        + "\n4. Biryani     - Rs.200"
                        + "\n5. Dosa        - Rs.100");

                break;

            case 2:

                String choice = "Yes";

                price = 0;

                while (choice.equalsIgnoreCase("Yes")) {

                    // Check array capacity
                    if (count == foodItems.length) {
                        System.out.println("Order storage is full!");
                        break;
                    }

                    System.out.print("Enter food item: ");
                    foodItem = sc.next();

                    if (foodItem.equalsIgnoreCase("Pizza")) {
                        price = 150;
                    }
                    else if (foodItem.equalsIgnoreCase("Burger")) {
                        price = 100;
                    }
                    else if (foodItem.equalsIgnoreCase("Sandwich")) {
                        price = 80;
                    }
                    else if (foodItem.equalsIgnoreCase("Biryani")) {
                        price = 200;
                    }
                    else if (foodItem.equalsIgnoreCase("Dosa")) {
                        price = 100;
                    }
                    else {
                        System.out.println("Invalid food item!");
                        continue;
                    }

                    System.out.print("Enter quantity: ");
                    quantity = sc.nextInt();

                    if (quantity <= 0) {
                        System.out.println("Invalid quantity!");
                        continue;
                    }

                    // Store order in arrays
                    foodItems[count] = foodItem;
                    quantities[count] = quantity;
                    prices[count] = price;

                    count++;

                    amount = price * quantity;

                    totalBill = totalBill + amount;

                    System.out.println("Item Amount: Rs." + amount);

                    System.out.print("Do you want to order another item? (Yes/No): ");
                    choice = sc.next();
                }

                break;

            case 3:

                System.out.println("========== TOTAL BILL ==========");

                // Display all ordered food items
                totalBill = 0;

                for (int i = 0; i < count; i++) {

                    if (quantities[i] > 0) {

                        amount = prices[i] * quantities[i];

                        System.out.println(foodItems[i] + " x "
                                + quantities[i] + " = Rs." + amount);

                        totalBill = totalBill + amount;
                    }
                }

                System.out.println("Your Total Bill: Rs." + totalBill);

                break;

            case 4:

                // Recalculate total bill
                totalBill = 0;

                for (int i = 0; i < count; i++) {
                    totalBill = totalBill + (prices[i] * quantities[i]);
                }

                discount = 0;

                if (totalBill > 500) {
                    discount = totalBill * 10 / 100;
                }

                finalPrice = totalBill - discount;

                System.out.println("Discount: Rs." + discount);
                System.out.println("Final Bill: Rs." + finalPrice);

                break;

            case 5:

                if (count == 0) {
                    System.out.println("No order available to cancel!");
                    break;
                }

                System.out.println("========== CANCEL ORDER ==========");

                System.out.print("Enter food name to cancel: ");
                String cancelFood = sc.next();

                boolean found = false;

                // Search food item in array
                for (int i = 0; i < count; i++) {

                    if (cancelFood.equalsIgnoreCase(foodItems[i])
                            && quantities[i] > 0) {

                        found = true;

                        System.out.println("Ordered Food: " + foodItems[i]);
                        System.out.println("Ordered Quantity: " + quantities[i]);

                        System.out.print("Enter quantity to cancel: ");
                        int cancelQuantity = sc.nextInt();

                        if (cancelQuantity > 0
                                && cancelQuantity <= quantities[i]) {

                            int cancelAmount = prices[i] * cancelQuantity;

                            totalBill = totalBill - cancelAmount;

                            quantities[i] = quantities[i] - cancelQuantity;

                            amount = prices[i] * quantities[i];

                            System.out.println("Order cancelled successfully!");

                            if (quantities[i] == 0) {
                                System.out.println("Your complete food order is cancelled!");
                            }
                            else {
                                System.out.println("Remaining Quantity: "
                                        + quantities[i]);
                            }

                            // Recalculate total bill
                            totalBill = 0;

                            for (int j = 0; j < count; j++) {
                                totalBill = totalBill
                                        + (prices[j] * quantities[j]);
                            }

                            // Recalculate discount
                            discount = 0;

                            if (totalBill > 500) {
                                discount = totalBill * 10 / 100;
                            }

                            finalPrice = totalBill - discount;

                            System.out.println("Updated Total Bill: Rs." + totalBill);
                            System.out.println("Updated Discount: Rs." + discount);
                            System.out.println("Updated Final Price: Rs." + finalPrice);

                        }
                        else {
                            System.out.println("Invalid quantity!");
                        }

                        break;
                    }
                }

                if (!found) {
                    System.out.println("Food item not found!");
                }

                break;

            case 6:

                System.out.println("Thank you for visiting!");

                break;

            default:

                System.out.println("Invalid choice");

            }

        } while (ch != 6);

        sc.close();
    }
}
