package util;

import model.Schedulable;
import algorithm.JobSequencingAlgorithm;
import java.util.List;

public final class ConsoleUI {

	private static final String BORDER = "=".repeat(68);
	private static final String THIN = "-".repeat(68);

	private ConsoleUI() {
	}

	public static void printBanner() {
		System.out.println(BORDER);
		System.out.println(" Job Sequencing Problem");
		System.out.println(" Scenario : University Assignment / Lab Submission Scheduling");
		System.out.println(" Course   : UECS2083 / UECS2453");
		System.out.println(BORDER);
	}

	public static void printAssignmentTable(List<? extends Schedulable> assignments) {
		System.out.println();
		System.out.println(BORDER);
		System.out.printf(" %-32s %-12s %-10s %s%n", "Name", "Course", "Deadline", "Marks");
		System.out.println(" " + THIN);
		for (Schedulable a : assignments) {
			System.out.printf(" %-32s %-12s %-10d %.0f%n", a.getName(), a.getCourseCode(), a.getDeadline(),
					a.getMarks());
		}
		System.out.println(BORDER);
		System.out.println();
	}

	public static void printAlgorithmMenu(List<JobSequencingAlgorithm> algorithms) {
		System.out.println(BORDER);
		System.out.println(" SELECT ALGORITHM");
		System.out.println(" " + THIN);
		for (int i = 0; i < algorithms.size(); i++) {
			JobSequencingAlgorithm alg = algorithms.get(i);
			System.out.printf(" [%d] %-40s  %s%n", i + 1, alg.getName(), alg.getTimeComplexity());
		}
		System.out.println(" " + THIN);
		System.out.printf(" [%d] Exit%n", algorithms.size() + 1);
		System.out.println(BORDER);
		System.out.print(" Enter choice: ");
	}

	public static void printAlgorithmInfo(JobSequencingAlgorithm alg) {
		System.out.println();
		System.out.println(BORDER);
		System.out.println(" Running  : " + alg.getName());
		System.out.println(" Strategy : " + alg.getDescription());
		System.out.println(" Structure: " + alg.getDataStructureUsed());
		System.out.println(BORDER);
	}

	public static void printError(String message) {
		System.out.println("[ERROR] " + message);
	}

	public static void printSeparator() {
		System.out.println(THIN);
	}

	public static void printBorder() {
		System.out.println(BORDER);
	}
}
