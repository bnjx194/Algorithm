package algorithm;

import model.Schedulable;
import java.util.ArrayList;
import java.util.List;

public class ScheduleResult {

	private final String algorithmName;
	private final String timeComplexity;
	private final String dataStructureUsed;
	private final List<Schedulable> scheduledJobs;
	private final List<Schedulable> skippedJobs;
	private final double totalMarks;
	private final long elapsedNanos;

	public ScheduleResult(String algorithmName, String timeComplexity, String dataStructureUsed,
			List<Schedulable> scheduledJobs, List<Schedulable> skippedJobs, double totalMarks, long elapsedNanos) {
		this.algorithmName = algorithmName;
		this.timeComplexity = timeComplexity;
		this.dataStructureUsed = dataStructureUsed;
		this.scheduledJobs = new ArrayList<>(scheduledJobs);
		this.skippedJobs = new ArrayList<>(skippedJobs);
		this.totalMarks = totalMarks;
		this.elapsedNanos = elapsedNanos;
	}

	public String getAlgorithmName() {
		return algorithmName;
	}

	public String getTimeComplexity() {
		return timeComplexity;
	}

	public String getDataStructureUsed() {
		return dataStructureUsed;
	}

	public List<Schedulable> getScheduledJobs() {
		return new ArrayList<>(scheduledJobs);
	}

	public List<Schedulable> getSkippedJobs() {
		return new ArrayList<>(skippedJobs);
	}

	public double getTotalMarks() {
		return totalMarks;
	}

	public long getElapsedNanos() {
		return elapsedNanos;
	}

	public void print() {
		String border = "=".repeat(68);
		String thin = "-".repeat(68);

		System.out.println("\n" + border);
		System.out.printf(" RESULT  :  %s%n", algorithmName);
		System.out.printf(" Complexity      : %s%n", timeComplexity);
		System.out.printf(" Data Structure  : %s%n", dataStructureUsed);
		System.out.printf(" Execution Time  : %.4f ms%n", elapsedNanos / 1_000_000.0);
		System.out.println(border);

		System.out.println("\n SCHEDULED ASSIGNMENTS:");
		printTableHeader();
		System.out.println(" " + thin);

		if (scheduledJobs.isEmpty()) {
			System.out.println(" (none)");
		} else {
			int slot = 1;
			for (Schedulable job : scheduledJobs) {
				System.out.printf(" %-4d  %-32s %-12s %-10d %.0f%n", slot++, job.getName(), job.getCourseCode(),
						job.getDeadline(), job.getMarks());
			}
		}

		System.out.println(" " + thin);
		System.out.printf(" %-49s TOTAL MARKS : %.0f%n", "", totalMarks);

		System.out.println("\n SKIPPED ASSIGNMENTS (could not be scheduled):");
		if (skippedJobs.isEmpty()) {
			System.out.println(" (all assignments scheduled successfully)");
		} else {
			printTableHeader();
			System.out.println(" " + thin);
			for (Schedulable job : skippedJobs) {
				System.out.printf(" %-4s  %-32s %-12s %-10d %.0f%n", "SKIP", job.getName(), job.getCourseCode(),
						job.getDeadline(), job.getMarks());
			}
		}

		System.out.println(border + "\n");
	}

	private void printTableHeader() {
		System.out.printf(" %-4s  %-32s %-12s %-10s %s%n", "Slot", "Name", "Course", "Deadline", "Marks");
	}
}
