/*******************************************************************************
 * Title: Assignment 1 
 * Author: Adam Garner
 * 
 * Created: 9/23/26 
 * Modified: 11/19/26 
 * Description: The purpose of this class is to make food objects. Each object 
 * stores the category of the food and its name. Objects can be created and 
 * copied. There are methods for obtaining category and name. toString returns 
 * the category and name separated by a comma.
 ******************************************************************************/

package lists;

public class Food {
  private final String category; // This is the type of food, such as candy.
  private final String name; // This is the food name, such as chocolate bar.
  
  // Create a Food object.
  public Food(String category, String name) {
    this.category = category;
    this.name = name;
  }

  // Create a new copy of a Food object.
  public Food(Food food) {
    this(food.category, food.name);
  }
  
  public String getCategory() {
    return this.category;
  }
  
  public String getName() {
    return this.name;
  }

  // Return the category and name as "category,name".
  public String toString() {
    return "%s,%s".formatted(category, name);
  }
}
