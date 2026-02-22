package util;

import java.util.Scanner;

public class InputHelper {

	public static int getInt(Scanner scanner, String prompt) {
		System.out.print(prompt);
		while (true) {
			try {
				return Integer.parseInt(scanner.nextLine());
			} catch (NumberFormatException e) {
				System.out.print("Invalid input. Please enter a valid integer: ");
			}
		}
	}

	public static double getDouble(Scanner scanner, String prompt) {
		System.out.print(prompt);
		while (true) {
			try {
				return Double.parseDouble(scanner.nextLine());
			} catch (NumberFormatException e) {
				System.out.print("Invalid input. Please enter a valid number: ");
			}
		}
	}

	public static String getString(Scanner scanner, String prompt) {
		System.out.print(prompt);
		return scanner.nextLine();
	}
}
