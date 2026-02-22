package cli;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import database.DeleteRecord;
import database.InsertRecord;
import database.UpdateRecord;
import database.ViewRecords;
import model.Purchase;
import util.InputHelper;

public class ProcurementCLI {

	private final Scanner scanner;

	public ProcurementCLI() {
		this.scanner = new Scanner(System.in);
	}

	public static void main(String[] args) {
		ProcurementCLI cli = new ProcurementCLI();
		cli.run();
	}

	private void run() {
		while (true) {
			System.out.println("\n--- Procurement System ---");
			System.out.println("1. Add a purchase");
			System.out.println("2. View purchases");
			System.out.println("3. Update a purchase");
			System.out.println("4. Delete a purchase");
			System.out.println("5. Exit");

			String choice = InputHelper.getString(scanner, "Enter your choice: ");

			switch (choice) {
			case "1":
				addPurchase();
				break;
			case "2":
				viewPurchases();
				break;
			case "3":
				updatePurchase();
				break;
			case "4":
				deletePurchase();
				break;
			case "5":
				System.out.println("Exiting the program. Goodbye!");
				scanner.close();
				return;
			default:
				System.out.println("Invalid choice. Please enter 1-5.");
				break;
			}
		}
	}

	private void addPurchase() {
		String name = InputHelper.getString(scanner, "Enter unit name: ");
		int quantity = InputHelper.getInt(scanner, "Enter unit quantity: ");
		double price = InputHelper.getDouble(scanner, "Enter unit price: ");

		try {
			InsertRecord.insertPurchase(new Purchase(name, quantity, price));
			System.out.println("Purchase added successfully.");
		} catch (SQLException e) {
			System.out.println("Error adding purchase: " + e.getMessage());
		}
	}

	private void viewPurchases() {
		try {
			List<Purchase> purchases = ViewRecords.getAllPurchases();

			if (purchases.isEmpty()) {
				System.out.println("No purchases found.");
				return;
			}

			System.out.println("\nExisting Purchases:");
			for (Purchase purchase : purchases) {
				System.out.println(purchase);
			}
		} catch (SQLException e) {
			System.out.println("Error retrieving purchases: " + e.getMessage());
		}
	}

	private void updatePurchase() {
		viewPurchases();

		int id = InputHelper.getInt(scanner, "Enter the ID of the purchase to update: ");
		String name = InputHelper.getString(scanner, "Enter new unit name: ");
		int quantity = InputHelper.getInt(scanner, "Enter new unit quantity: ");
		double price = InputHelper.getDouble(scanner, "Enter new unit price: ");

		try {
			boolean updated = UpdateRecord.updatePurchase(id, new Purchase(name, quantity, price));
			if (updated) {
				System.out.println("Purchase with ID " + id + " updated successfully.");
			} else {
				System.out.println("No purchase found with ID " + id + ".");
			}
		} catch (SQLException e) {
			System.out.println("Error updating purchase: " + e.getMessage());
		}
	}

	private void deletePurchase() {
		viewPurchases();

		int id = InputHelper.getInt(scanner, "Enter the ID of the purchase to delete: ");

		try {
			boolean deleted = DeleteRecord.deletePurchase(id);
			if (deleted) {
				System.out.println("Purchase with ID " + id + " deleted successfully.");
			} else {
				System.out.println("No purchase found with ID " + id + ".");
			}
		} catch (SQLException e) {
			System.out.println("Error deleting purchase: " + e.getMessage());
		}
	}
}
