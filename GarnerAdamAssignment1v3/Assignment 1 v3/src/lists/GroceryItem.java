/*******************************************************************************
 * Title: Assignment 1 
 * Author: Adam Garner
 * 
 * Created: 9/23/26 
 * Modified: 11/19/26 
 * Description: This class builds off of the Food class. An ID number and 
 * quantity are stored in addition to the corresponding food object. Objects can
 * be created and copied. Id, food, and quantity can be obtained. This
 * information can be copied, placed in an array, and returned in string format.
 ******************************************************************************/

package lists;

public class GroceryItem {
  private final int id; // id is used to identify Food and GroceryItem objects.
  private final Food food; // This field allows for storage of Food objects
  private final int quantity; // quantity tracks the amount of food needed.

  // Create a GroceryItem object.
  public GroceryItem(int id, Food food, int quantity) {
    this.id = id;
    this.food = food;
    this.quantity = quantity;
  }

  // Create a copy of a given GroceryItem object.
  public GroceryItem(GroceryItem groceryItem) {
    this(groceryItem.id, groceryItem.food, groceryItem.quantity);
  }

  public int getId() {
    return this.id;
  }

  public Food getFood() {
    return this.food;
  }

  public int getQuantity() {
    return this.quantity;
  }

  // Store id, category, name, and quantity in an array.
  public Object[] toArray() {
    Object[] array =
        {this.id, this.food.getCategory(), this.food.getName(), this.quantity};
    
    return array;
  }

  // Return a copy of the GroceryItem object it was called on.
  public GroceryItem copy() {
    return new GroceryItem(this);
  }

  // Return "id,category,name,quantity" in string format after storing
  // each component in an array.
  public String toString() {
    Object[] groceryItemContents = this.toArray();
    return String.format("%d,%s,%s,%d", groceryItemContents);
  }
}
