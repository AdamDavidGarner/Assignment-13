package tests;

import lists.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class GroceryListTest {

    /**
     * This test class validates the functionality of the loadGroceryListFromFile method
     * in the lists.GroceryList class. The method reads a CSV file containing grocery list
     * information and updates the internal state of a lists.GroceryList object accordingly.
     */

    public static void main(String[] args) throws IOException {
        runAllTests();
    }

    /**
     * A simple assertion method to check conditions in tests.
     * Throws an AssertionError if the condition is false.
     *
     * @param condition the condition to check
     */
    public static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Test failed");
        }
    }


    public static void testLoadGroceryListFromFile_ValidFile() throws IOException {
        // Arrange
        File tempFile = File.createTempFile("groceryList", ".csv");
        String fileContent = """
                ID,Category,Name,Quantity
                1,Fruit,Apple,10
                2,Vegetable,Carrot,5
                """;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write(fileContent);
        }
        GroceryList groceryList = new GroceryList();

        // Act
        groceryList.loadListFromFile(tempFile.getAbsolutePath());

        // Assert
        String[] expectedHeader = {"ID", "Category", "Name", "Quantity"};
        check(Arrays.equals(expectedHeader, groceryList.getHeader()));

        Object[][] expectedRows = {
                {1, "Fruit", "Apple", 10},
                {2, "Vegetable", "Carrot", 5}
        };

        check(Arrays.deepEquals(expectedRows, groceryList.getAllItems()));

        // Clean up
        if (!tempFile.delete())
            System.err.println("Failed to delete temporary file: " + tempFile.getAbsolutePath());
    }

    public static void testLoadGroceryListFromFile_FileNotFound() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        String nonExistentFileName = "non_existent_file.csv";

        // Act & Assert
        try {
            groceryList.loadListFromFile(nonExistentFileName);
            check(false); // Should not reach here, expect an exception
        } catch (IOException e) {
            // caught exception as expected
        }
    }

    public static void testLoadGroceryListFromFile_LargeNumberOfItems() throws IOException {
        // Arrange
        File tempFile = File.createTempFile("groceryList", ".csv");
        StringBuilder fileContent = new StringBuilder("ID,Category,Name,Quantity\n");
        for (int i = 1; i <= 100; i++) {
            fileContent.append(i).append(",Category").append(i).append(",Item").append(i)
                    .append(",").append(i * 10).append("\n");
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write(fileContent.toString());
        }
        GroceryList groceryList = new GroceryList();

        // Act
        groceryList.loadListFromFile(tempFile.getAbsolutePath());

        // Assert
        check(100 == groceryList.getAllItems().length);

        Object[][] allRows = groceryList.getAllItems();
        for (int i = 0; i < 100; i++) {
            check(Arrays.equals(
                    new Object[]{i + 1, "Category" + (i + 1), "Item" + (i + 1), (i + 1) * 10},
                    allRows[i])
            );
        }

        // Clean up
        if (!tempFile.delete())
            System.err.println("Failed to delete temporary file: " + tempFile.getAbsolutePath());
    }

    public static void testSaveGroceryListToFile_ValidFile() throws IOException {
        // Arrange
        File tempFile = File.createTempFile("groceryList", ".csv");
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));
        groceryList.addItem(new GroceryItem(2, new Food("Vegetable", "Carrot"), 5));

        // Act
        groceryList.saveListToFile(tempFile.getAbsolutePath());

        // Assert
        String expectedContent = """
                ID,Category,Name,Quantity
                1,Fruit,Apple,10
                2,Vegetable,Carrot,5
                """;
        String actualContent = new String(java.nio.file.Files.readAllBytes(tempFile.toPath()));
        check(expectedContent.equals(actualContent));

        // Clean up
        if (!tempFile.delete())
            System.err.println("Failed to delete temporary file: " + tempFile.getAbsolutePath());
    }

    public static void testSaveGroceryListToFile_FileNotFound() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));

        // Act & Assert
        try {
            groceryList.saveListToFile("non_existent_directory/groceryList.csv");
            check(false); // Should not reach here, expect an exception
        } catch (IOException e) {
            // caught exception as expected
        }
    }

    public static void testAddItem_ValidItem() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        GroceryItem item = new GroceryItem(1, new Food("Fruit", "Apple"), 10);

        // Act
        boolean result = groceryList.addItem(item);

        // Assert
        check(result);
        check(groceryList.getAllItems().length == 1);
        check(groceryList.getAllItems()[0][0].equals(1));
    }

    public static void testAddItem_ListFull() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        for (int i = 0; i < GroceryList.MAX_ITEMS; i++) {
            groceryList.addItem(new GroceryItem(i + 1, new Food("Category" + (i + 1), "Item" + (i + 1)), i * 10));
        }

        // Act
        boolean result = groceryList.addItem(new GroceryItem(101, new Food("Fruit", "Banana"), 5));

        // Assert
        check(!result); // Should not be able to add more items
    }

    public static void testRemoveItem_ValidId() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));

        // Act
        boolean result = groceryList.removeItem(1);

        // Assert
        check(result);
        check(groceryList.getAllItems().length == 0);
    }

    public static void testRemoveItem_InvalidId() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));

        // Act
        boolean result = groceryList.removeItem(2); // ID 2 does not exist

        // Assert
        check(!result); // Should not be able to remove non-existing item
    }

    public static void testFindItem_ValidId() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));

        // Act
        GroceryItem foundItem = groceryList.findItem(1);

        // Assert
        check(foundItem != null);
        check(foundItem.getId() == 1);
        check(foundItem.getFood().getName().equals("Apple"));
    }

    public static void testFindItem_InvalidId() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));

        // Act
        GroceryItem foundItem = groceryList.findItem(2); // ID 2 does not exist

        // Assert
        check(foundItem == null); // Should return null for non-existing item
    }

    public static void testGetHeader() {
        GroceryList groceryList = new GroceryList();
        String[] expectedHeader = {"ID", "Category", "Name", "Quantity"};
        check(Arrays.equals(expectedHeader, groceryList.getHeader()));
    }

    public static void testGetAllItems() {
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));
        groceryList.addItem(new GroceryItem(2, new Food("Vegetable", "Carrot"), 5));

        Object[][] expectedRows = {
                {1, "Fruit", "Apple", 10},
                {2, "Vegetable", "Carrot", 5}
        };

        check(Arrays.deepEquals(expectedRows, groceryList.getAllItems()));
    }

    public static void testFindItemsNotFound() {
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));
        GroceryItem foundItem = groceryList.findItem(2); // ID 2 does not exist
        check(foundItem == null); // Should return null for non-existing item
    }



    public static void runAllTests() throws IOException {
        testLoadGroceryListFromFile_ValidFile();
        testLoadGroceryListFromFile_FileNotFound();
        testLoadGroceryListFromFile_LargeNumberOfItems();
        testSaveGroceryListToFile_ValidFile();
        testSaveGroceryListToFile_FileNotFound();
        testAddItem_ValidItem();
        testAddItem_ListFull();
        testRemoveItem_ValidId();
        testRemoveItem_InvalidId();
        testFindItem_ValidId();
        testFindItem_InvalidId();
        testGetHeader();
        testGetAllItems();
        testFindItemsNotFound();

        System.out.println("All tests passed for the lists.GroceryList class!");
    }
}