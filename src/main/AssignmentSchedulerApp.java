package main;

import algorithm.*;
import io.DataLoader;
import io.FileDataLoader;
import io.RandomDataLoader;
import model.Assignment;
import util.ConsoleUI;
import util.InputHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class AssignmentSchedulerApp {

	private static final List<JobSequencingAlgorithm> ALGORITHMS = Arrays.asList(new GreedyProfitAlgorithm(),
			new DynamicProgrammingAlgorithm(), new BruteForceAlgorithm(), new BranchAndBoundAlgorithm());

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ConsoleUI.printBanner();

		List<Assignment> assignments = loadDataset(scanner);

		if (assignments == null || assignments.isEmpty()) {
			ConsoleUI.printError("No assignments loaded. Exiting.");
			scanner.close();
			return;
		}

		ConsoleUI.printAssignmentTable(assignments);

		boolean running = true;
		while (running) {
			ConsoleUI.printAlgorithmMenu(ALGORITHMS);

			int choice = InputHelper.readInt(scanner, 1, ALGORITHMS.size() + 1);

			if (choice == ALGORITHMS.size() + 1) {
				System.out.println("\n Goodbye!");
				running = false;

			} else {
				JobSequencingAlgorithm alg = ALGORITHMS.get(choice - 1);
				ConsoleUI.printAlgorithmInfo(alg);

				ScheduleResult result = alg.run(new ArrayList<>(assignments));
				result.print();

				while (true) {
					System.out.print(" Run another algorithm? (Y/N): ");
					String again = scanner.nextLine().trim().toUpperCase();
					if (again.equals("Y")) {
						break;
					} else if (again.equals("N")) {
						System.out.println("\n Goodbye!");
						running = false;
						break;
					} else {
						System.out.println(" Invalid input. Please enter 'Y' or 'N'.");
					}
				}
			}
		}

		scanner.close();
	}

	private static List<Assignment> loadDataset(Scanner scanner) {
		System.out.println();
		System.out.println(" SELECT DATA INPUT METHOD");
		System.out.println(" [1] Load from file  (data/assignments.txt)");
		System.out.println(" [2] Generate randomly");
		System.out.print(" Enter choice: ");

		int choice = InputHelper.readInt(scanner, 1, 2);

		DataLoader loader;

		if (choice == 1) {
			loader = chooseFileLoader(scanner);
			if (loader == null)
				return null;
		} else {
			loader = buildRandomLoader(scanner);
			if (loader == null)
				return null;
		}

		try {
			List<Assignment> list = loader.load();
			if (list.isEmpty()) {
				ConsoleUI.printError("No valid assignments found in: " + loader.getSourceDescription());
				return null;
			}
			return list;
		} catch (RuntimeException e) {
			ConsoleUI.printError(e.getMessage());
			return null;
		}
	}

	private static DataLoader chooseFileLoader(Scanner scanner) {
		File dataFolder = new File("data");
		String filePath = "data/assignments.txt"; // default

		if (dataFolder.exists() && dataFolder.isDirectory()) {
			File[] txtFiles = dataFolder.listFiles(f -> f.isFile() && f.getName().endsWith(".txt"));

			if (txtFiles != null && txtFiles.length > 0) {
				System.out.println();
				System.out.println(" Available data files:");
				for (int i = 0; i < txtFiles.length; i++) {
					System.out.printf(" [%d] %s%n", i + 1, txtFiles[i].getName());
				}
				System.out.print(" Select file number: ");
				int fileChoice = InputHelper.readInt(scanner, 1, txtFiles.length);
				filePath = txtFiles[fileChoice - 1].getPath();
			} else {
				System.out.println(" No .txt files found in data/. Enter file path manually:");
				System.out.print(" Path: ");
				filePath = InputHelper.readString(scanner, " Path: ");
			}
		} else {
			System.out.print(" Enter file path: ");
			filePath = InputHelper.readString(scanner, " Enter file path: ");
		}

		try {
			return new FileDataLoader(filePath);
		} catch (IllegalArgumentException e) {
			ConsoleUI.printError(e.getMessage());
			return null;
		}
	}

	private static DataLoader buildRandomLoader(Scanner scanner) {
		try {
			System.out.print("\n Number of assignments to generate (1-10): ");
			int count = InputHelper.readInt(scanner, 1, 10);

			System.out.print(" Minimum deadline in days (>= 1): ");
			int dMin = InputHelper.readInt(scanner, 1, 365);

			System.out.print(" Maximum deadline in days (>= " + dMin + "): ");
			int dMax = InputHelper.readInt(scanner, dMin, 365);

			System.out.println(" Marks will be randomly chosen from: 10, 15, 20, 25, 30, 35, 40");

			return new RandomDataLoader(count, dMin, dMax);

		} catch (IllegalArgumentException e) {
			ConsoleUI.printError(e.getMessage());
			return null;
		}
	}
}