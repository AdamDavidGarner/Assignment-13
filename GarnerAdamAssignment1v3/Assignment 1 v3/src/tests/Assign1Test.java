package tests;

import java.io.IOException;

public class Assign1Test {

    public static void main(String[] args) throws IOException {
        System.out.println("This is a test for the grocery list application.");

        /*
         * The following code tests the functionality of the lists.Food, lists.GroceryItem, and lists.GroceryList classes.
         * It assumes that the respective classes have been implemented.
         *
         * You can run this code to ensure that all tests pass successfully.
         *
         * If a test fails, it will throw an AssertionError with the message "Test failed" and stop the execution of your program.
         * An error message will be printed to the console indicating which test failed.
         * The error message will help you identify the issue in your code.
         *
         * You can comment out the test cases that you want to skip.
         */

        // Run tests for lists.Food class
        FoodTest.runAllTests();
        // Run tests for the lists.GroceryItem class
        GroceryItemTest.runAllTests();
        // Run tests for the lists.GroceryList class
        GroceryListTest.runAllTests();

        System.out.println("All tests completed successfully!");

    }

}
