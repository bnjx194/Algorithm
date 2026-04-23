package util;

import java.util.Scanner;

public final class InputHelper {

	private InputHelper() {
	}

	public static int readInt(Scanner scanner, int min, int max) {
		while (true) {
			try {
				String line = scanner.nextLine().trim();
				int value = Integer.parseInt(line);
				if (value >= min && value <= max)
					return value;
				System.out.print(" Please enter a number between " + min + " and " + max + ": ");
			} catch (NumberFormatException e) {
				System.out.print(" Invalid input. Enter a whole number (" + min + "-" + max + "): ");
			}
		}
	}

	public static String readString(Scanner scanner, String reprompt) {
		while (true) {
			String line = scanner.nextLine().trim();
			if (!line.isEmpty())
				return line;
			System.out.print(reprompt);
		}
	}
}
