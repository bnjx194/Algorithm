package algorithm;

import model.Schedulable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BruteForceAlgorithm extends AbstractJobSequencingAlgorithm {

	public BruteForceAlgorithm() {
		super("Brute Force", "Try all possible job orders and select the best valid schedule.", "O(n! * n)",
				"ArrayList + Permutations");
	}

	@Override
	protected ScheduleResult schedule(List<? extends Schedulable> jobs) {

		List<Schedulable> list = new ArrayList<>(jobs);

		List<List<Schedulable>> permutations = new ArrayList<>();
		generatePermutations(list, 0, permutations);

		double bestScore = 0;
		List<Schedulable> bestSchedule = new ArrayList<>();

		for (List<Schedulable> order : permutations) {

			List<Schedulable> tempSchedule = new ArrayList<>();
			double score = 0;

			int currentDay = 1;

			for (Schedulable job : order) {
				if (currentDay <= job.getDeadline()) {
					tempSchedule.add(job);
					score += job.getMarks();
					currentDay++;
				}
			}

			if (score > bestScore) {
				bestScore = score;
				bestSchedule = new ArrayList<>(tempSchedule);
			}
		}

		List<Schedulable> skipped = findSkipped(jobs, bestSchedule);

		return new ScheduleResult(name, timeComplexity, dataStructureUsed, bestSchedule, skipped, bestScore, 0L);
	}

	private void generatePermutations(List<Schedulable> list, int index, List<List<Schedulable>> result) {

		if (index == list.size()) {
			result.add(new ArrayList<>(list));
			return;
		}

		for (int i = index; i < list.size(); i++) {
			Collections.swap(list, i, index);
			generatePermutations(list, index + 1, result);
			Collections.swap(list, i, index);
		}
	}
}