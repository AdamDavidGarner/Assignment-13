package lists;

import javax.swing.*;
import java.io.IOException;

/**
 * <p> Title: APC 390 Assignment #1 </p>
 * <p> Description: Interactive Grocery List Builder.
 * <p> Copyright: Copyright (c) 2025 </p>
 * <p> Company: UWRF </p>
 * 
 * @author Jacob Hendricks
 * @version 1.0
 */
public class Assign1Main {
	private static final int LOAD = 1, SAVE = 2, ADD = 3, REMOVE = 4, FIND = 5, DISPLAY = 6, QUIT = 7;

	private static final String welcomeMessage = """
            This program implements an interactive grocery list builder.
            You can add new items or remove items from a grocery list.
            You can also load a list from a file or save a current
            list to a file.
            """;
	private static final String promptMessage = """
            What would you like to do?
            Please enter the number corresponding to the action you would like:
               %d: Load a list from a file
               %d: Save current list to a file
               %d: Add an item to the current list
               %d: Remove an item from the current list
               %d: Find an item by ID
               %d: Display the current list
               %d: Quit
            """.formatted(LOAD, SAVE, ADD, REMOVE, FIND, DISPLAY, QUIT);

	public static void main(String[] args) throws IOException {

		JOptionPane.showMessageDialog(null, welcomeMessage);
		GroceryList myGroceryList = new GroceryList();

		int userSelection = 0;
		while (userSelection != QUIT) {
			userSelection = Integer.parseInt(JOptionPane.showInputDialog(promptMessage));
			processSelection(myGroceryList, userSelection);
		}
	}

	private static void processSelection(GroceryList myGroceryList, int userSelection) throws IOException {

		/* Remember that you can have text files in your project.
		 * The following line will print the current working directory.
		 * This is the directory where the program is running.
		 * You can place your text files in this directory, and your program
		 * will be able to find them using only the file name.
		 */
		System.out.println("Your current working directory is: " + System.getProperty("user.dir"));

		// Declare variables to hold user input
		String fileName, category, name;
		int id, quantity;

		switch (userSelection) {
			case LOAD:
				fileName = JOptionPane.showInputDialog("Please enter the name of the CSV file to load");
				System.out.println("Opening the file '" + fileName + "'.");
				myGroceryList.loadListFromFile(fileName);
				break;
			case SAVE:
				fileName = JOptionPane.showInputDialog("Please enter the name of the CSV file to which to save");
				myGroceryList.saveListToFile(fileName);
				break;
			case ADD:
				id = Integer.parseInt(JOptionPane.showInputDialog("Please enter an ID for the grocery item"));
				category = JOptionPane.showInputDialog("Please enter the category for the grocery item");
				name = JOptionPane.showInputDialog("Please enter a name for the grocery item");
				quantity = Integer.parseInt(JOptionPane.showInputDialog("Please enter a quantity for the grocery item"));

				boolean added = myGroceryList.addItem(id, category, name, quantity);
				if (added) {
					JOptionPane.showMessageDialog(null, "Item with ID " + id + " has been added.");
				} else {
					JOptionPane.showMessageDialog(null, "Failed to add item. The grocery list may be full or may already contain the ID.");
				}
				break;
			case REMOVE:
				id = Integer.parseInt(JOptionPane.showInputDialog("Please enter the ID of the item you want to remove from the table"));

				boolean removed = myGroceryList.removeItem(id);
				if (removed) {
					JOptionPane.showMessageDialog(null, "Item with ID " + id + " has been removed.");
				} else {
					JOptionPane.showMessageDialog(null, "No item found with the ID: " + id);
				}
				break;
			case FIND:
				id = Integer.parseInt(JOptionPane.showInputDialog("Please enter the ID of the item you want to find."));

				GroceryItem item = myGroceryList.findItem(id);
				if (item != null) {
					JOptionPane.showMessageDialog(null, item);
				} else {
					JOptionPane.showMessageDialog(null, "No item found with the ID: " + id);
				}
				break;
			case DISPLAY:
				System.out.println(myGroceryList);
				Object[] cols = myGroceryList.getHeader();
				Object[][] rows = myGroceryList.getAllItems();

				JTable table = new JTable(rows, cols); // Create a JTable to display the grocery list
				table.setEnabled(false); // Make the table read-only
				JScrollPane scrollPane = new JScrollPane(table); // Add the table to a scroll pane. This adds a scroll bar to the table when there are many rows.
				JOptionPane.showMessageDialog(null, scrollPane, "Current Grocery List", JOptionPane.INFORMATION_MESSAGE);
				break;
			case QUIT:
				JOptionPane.showMessageDialog(null, "Have a nice day");
				break;
			default:
				JOptionPane.showMessageDialog(null, "Invalid Input", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
}
