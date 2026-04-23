package algorithm;

import model.Schedulable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DynamicProgrammingAlgorithm extends AbstractJobSequencingAlgorithm {

	public DynamicProgrammingAlgorithm() {
		super("Dynamic Programming",
				"Fill a 2-D DP table dp[i][t] = best marks from first i assignments "
						+ "using exactly t slots; backtrack from the max value to find selections.",
				"O(n * D)  where D = max deadline", "double[][] 2-D array  (DP memoisation table)");
	}

	@Override
	protected ScheduleResult schedule(List<? extends Schedulable> jobs) {

		List<Schedulable> sorted = new ArrayList<>(jobs);
		sorted.sort(Comparator.comparingInt(Schedulable::getDeadline));

		int n = sorted.size();
		int maxD = maxDeadline(jobs);

		double[][] dp = new double[n + 1][maxD + 1];

		for (int i = 1; i <= n; i++) {
			Schedulable job = sorted.get(i - 1);

			for (int t = 0; t <= maxD; t++) {
				dp[i][t] = dp[i - 1][t];
			}

			int maxPossibleSlots = Math.min(i, maxD);

			for (int t = 1; t <= maxPossibleSlots; t++) {
				if (job.getDeadline() >= t) {
					double withJob = dp[i - 1][t - 1] + job.getMarks();
					if (withJob > dp[i][t]) {
						dp[i][t] = withJob;
					}
				}
			}
		}

		int bestT = 0;
		double maxProfit = 0;
		for (int t = 0; t <= maxD; t++) {
			if (dp[n][t] > maxProfit) {
				maxProfit = dp[n][t];
				bestT = t;
			}
		}

		boolean[] selected = new boolean[n + 1];

		int t = bestT;

		for (int i = n; i >= 1; i--) {
			if (dp[i][t] != dp[i - 1][t]) {
				selected[i] = true;
				t--;
			}
		}

		List<Schedulable> scheduled = new ArrayList<>();
		for (int i = 1; i <= n; i++) {
			if (selected[i]) {
				scheduled.add(sorted.get(i - 1));
			}
		}

		List<Schedulable> skipped = findSkipped(jobs, scheduled);

		return new ScheduleResult(name, timeComplexity, dataStructureUsed, scheduled, skipped, maxProfit, 0L);
	}
}