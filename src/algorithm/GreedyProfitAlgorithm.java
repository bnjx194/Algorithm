package algorithm;

import model.Schedulable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GreedyProfitAlgorithm extends AbstractJobSequencingAlgorithm {

	public GreedyProfitAlgorithm() {
		super("Greedy Algorithm (Profit-Based)",
				"Sort by marks descending; assign each assignment to the latest "
						+ "free day slot <= its deadline using a boolean array.",
				"O(n * d)  where d = max deadline  [≈ O(n²) when d ~ n]", "boolean[] array  (slot occupancy tracker)");
	}

	@Override
	protected ScheduleResult schedule(List<? extends Schedulable> jobs) {

		List<Schedulable> sorted = new ArrayList<>(jobs);
		sorted.sort(Comparator.comparingDouble(Schedulable::getMarks).reversed());

		int maxD = maxDeadline(jobs);

		boolean[] slotTaken = new boolean[maxD + 1];
		Schedulable[] slotHolder = new Schedulable[maxD + 1];

		for (Schedulable job : sorted) {
			int start = Math.min(job.getDeadline(), maxD);
			for (int t = start; t >= 1; t--) {
				if (!slotTaken[t]) {
					slotTaken[t] = true;
					slotHolder[t] = job;
					break;
				}
			}
		}

		List<Schedulable> scheduled = new ArrayList<>();
		double totalMarks = 0;

		for (int t = 1; t <= maxD; t++) {
			if (slotHolder[t] != null) {
				scheduled.add(slotHolder[t]);
				totalMarks += slotHolder[t].getMarks();
			}
		}

		List<Schedulable> skipped = findSkipped(jobs, scheduled);

		return new ScheduleResult(name, timeComplexity, dataStructureUsed, scheduled, skipped, totalMarks, 0L);
	}
}
