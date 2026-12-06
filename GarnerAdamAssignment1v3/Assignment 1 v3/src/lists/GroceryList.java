/*******************************************************************************
 * Title: Assignment 1 
 * Author: Adam Garner
 * 
 * Created: 9/23/26 
 * Modified: 11/19/26 
 * Description: This class builds off of the GroceryItem class. A list of 
 * grocery items and a header for them are kept. There is also a limit for the
 * maximum number of items in the list and a counter for the number of items
 * currently in the list. The purpose of the class is to accurately load, save, 
 * find, add, and remove grocery items. The final list of items, with its 
 * header, can be returned as a string.
 ******************************************************************************/

package lists;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class GroceryList {
  public static final int MAX_ITEMS = 300; // This is the maximum array length.
  private String[] header; // This stores header information.
  private final GroceryItem[] groceryItems; // This stores GroceryItem objects.
  private int itemCount = 0; // This counts the objects in the list.

  // initialize GroceryList objects with an array with max storage and
  // a header to describe data members of the Food and GroceryItem classes.
  public GroceryList() {
    this.groceryItems = new GroceryItem[MAX_ITEMS];
    this.header = new String[] {"ID", "Category", "Name", "Quantity"};
  }

  public void loadListFromFile(String fileName) throws IOException {
    // Set up bufferedReader and save the first line of the file.
    FileReader fileReader = new FileReader(fileName);
    BufferedReader bufferedReader = new BufferedReader(fileReader);
    String currentLine = bufferedReader.readLine();
    
    // Confirm the file is not empty and skip the header.
    if (currentLine != null) {
      currentLine = bufferedReader.readLine();
    }
    
    // Parse each line after the header and add it to the grocery 
    // list if the maximum number of items has not been reached.
    while (currentLine != null) {
      if (this.itemCount < MAX_ITEMS) {
        String[] storeLine = currentLine.split(",");
        int storeId = Integer.parseInt(storeLine[0]);
        String storeCategory = storeLine[1];
        String storeName = storeLine[2];
        int storeQuantity = Integer.parseInt(storeLine[3]);
        addItem(storeId, storeCategory, storeName, storeQuantity);
      }
      currentLine = bufferedReader.readLine();
    }
    
    bufferedReader.close();
  }

  public void saveListToFile(String fileName) throws IOException {
    PrintWriter fileWriter = new PrintWriter(fileName); // Create PrintWriter.
    fileWriter.print(this); // Use toString to print GroceryList with printWriter.
    fileWriter.close(); // Close PrintWriter when finished.
  }

  public boolean addItem(GroceryItem item) {
    // Return false if the list is full or the item was found in the list.
    int itemId = item.getId();
    GroceryItem foundItem = findItem(itemId);
    if (this.itemCount == MAX_ITEMS || foundItem != null) {
      return false;
    }
    
    // Add the item at the next available position, increment the count, and 
    // return true.
    this.groceryItems[this.itemCount] = item;
    this.itemCount++;
    
    return true;
  }

  // Add the grocery item by creating a GroceryItem object and
  // calling the other version of addItem.
  public boolean addItem(int id, String category, String name, int quantity) {
    Food addedFood = new Food(category, name);
    GroceryItem addedGroceryItem = new GroceryItem(id, addedFood, quantity);
    return addItem(addedGroceryItem);
  }

  public String[] getHeader() {
    return this.header;
  }

  public Object[][] getAllItems() {
    // Create a 2 dimensional array with space allocated for each object.
    Object[][] allItems = new Object[this.itemCount][];
    
    // Convert each object into an array and add it to the array's 2nd dimension.
    for (int i = 0; i < this.itemCount; i++) {
      allItems[i] = this.groceryItems[i].toArray();
    }
    
    return allItems;
  }

  // remove the item by replacing it with the last item in the
  // array if the id matches. Then replace the last item position with null.
  public boolean removeItem(int id) {
    for (int i = 0; i < this.itemCount; i++) {
      int arrayItemId = this.groceryItems[i].getId();
      if (arrayItemId == id) {
        this.groceryItems[i] = this.groceryItems[this.itemCount - 1];
        this.groceryItems[this.itemCount - 1] = null;
        this.itemCount--;
        
        return true;
      }
    }
    
    return false;
  }

  // Return the item if the ids match. Otherwise, return null.
  public GroceryItem findItem(int id) {
    for (int i = 0; i < this.itemCount; i++) {
      int arrayItemId = this.groceryItems[i].getId();
      if (arrayItemId == id) {
        return this.groceryItems[i];
      }
    }
    
    return null;
  }

  // 
  public String toString() {
    // Add the header to groceryListString.
    Object[] objectTypeHeader = (Object[]) this.header;
    String groceryListString = 
      String.format("%s,%s,%s,%s\n", objectTypeHeader);
    
    // Add "id,category,name,quantity" to groceryListString for each object.
    for (int i = 0; i < this.itemCount; i++) {
      groceryListString += String.format("%s\n", this.groceryItems[i]);
    }
    
    return groceryListString;
  }

}