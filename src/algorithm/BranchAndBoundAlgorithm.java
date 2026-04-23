package algorithm;

import model.Schedulable;
import java.util.*;

public class BranchAndBoundAlgorithm extends AbstractJobSequencingAlgorithm {

	public BranchAndBoundAlgorithm() {
		super("Branch and Bound", "Explore job orders, prune branches that can't beat current best.",
				"O(2^n)  [worst case, but practically much faster due to pruning]", "PriorityQueue, Bound Calculation");
	}

	private static class Node {
		Schedulable[] slots;
		boolean[] slotTaken;
		int level;
		double marksCollected;
		double upperBound;

		Node(Schedulable[] slots, boolean[] slotTaken, int level, double marksCollected, double upperBound) {
			this.slots = slots;
			this.slotTaken = slotTaken;
			this.level = level;
			this.marksCollected = marksCollected;
			this.upperBound = upperBound;
		}
	}

	@Override
	protected ScheduleResult schedule(List<? extends Schedulable> jobs) {

		int totalJobs = jobs.size();
		int maxSlot = maxDeadline(jobs);

		List<Schedulable> sortedJobs = new ArrayList<>(jobs);
		sortedJobs.sort((a, b) -> Double.compare(b.getMarks(), a.getMarks()));

		double bestMarks = 0;
		List<Schedulable> bestSchedule = new ArrayList<>();

		PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingDouble((Node n) -> -n.upperBound));

		boolean[] emptySlotTaken = new boolean[maxSlot + 1];
		double rootBound = computeUpperBound(emptySlotTaken, 0, 0, sortedJobs, totalJobs, maxSlot);
		queue.add(new Node(new Schedulable[maxSlot + 1], emptySlotTaken, 0, 0, rootBound));

		while (!queue.isEmpty()) {
			Node current = queue.poll();

			if (current.upperBound <= bestMarks) {
				continue;
			}

			if (current.level == totalJobs) {
				if (current.marksCollected > bestMarks) {
					bestMarks = current.marksCollected;
					bestSchedule = extractSchedule(current.slots, maxSlot);
				}
				continue;
			}

			Schedulable job = sortedJobs.get(current.level);

			int slotForJob = findLatestFreeSlot(current.slotTaken, job.getDeadline(), maxSlot);

			if (slotForJob != -1) {
				boolean[] newSlotTaken = Arrays.copyOf(current.slotTaken, current.slotTaken.length);
				Schedulable[] newSlots = Arrays.copyOf(current.slots, current.slots.length);

				newSlotTaken[slotForJob] = true;
				newSlots[slotForJob] = job;

				double newMarks = current.marksCollected + job.getMarks();
				double newBound = computeUpperBound(newSlotTaken, current.level + 1, newMarks, sortedJobs, totalJobs,
						maxSlot);

				if (newBound > bestMarks) {
					queue.add(new Node(newSlots, newSlotTaken, current.level + 1, newMarks, newBound));
				}
			}

			double skipBound = computeUpperBound(current.slotTaken, current.level + 1, current.marksCollected,
					sortedJobs, totalJobs, maxSlot);

			if (skipBound > bestMarks) {
				queue.add(new Node(Arrays.copyOf(current.slots, current.slots.length),
						Arrays.copyOf(current.slotTaken, current.slotTaken.length), current.level + 1,
						current.marksCollected, skipBound));
			}
		}

		List<Schedulable> skipped = findSkipped(jobs, bestSchedule);

		return new ScheduleResult(name, timeComplexity, dataStructureUsed, bestSchedule, skipped, bestMarks, 0L);
	}

	private int findLatestFreeSlot(boolean[] slotTaken, int deadline, int maxSlot) {
		int searchFrom = Math.min(deadline, maxSlot); 
		for (int t = searchFrom; t >= 1; t--) {
			if (!slotTaken[t]) {
				return t; 
			}
		}
		return -1;
	}

	private double computeUpperBound(boolean[] slotTaken, int level, double marksCollected,
			List<Schedulable> sortedJobs, int totalJobs, int maxSlot) {
		double bound = marksCollected;
		boolean[] tempSlotTaken = Arrays.copyOf(slotTaken, slotTaken.length);

		for (int i = level; i < totalJobs; i++) {
			Schedulable job = sortedJobs.get(i);
			int slot = findLatestFreeSlot(tempSlotTaken, job.getDeadline(), maxSlot);
			if (slot != -1) {
				tempSlotTaken[slot] = true;
				bound += job.getMarks();
			}
		}
		return bound;
	}

	private List<Schedulable> extractSchedule(Schedulable[] slots, int maxSlot) {
		List<Schedulable> schedule = new ArrayList<>();
		for (int s = 1; s <= maxSlot; s++) {
			if (slots[s] != null) {
				schedule.add(slots[s]);
			}
		}
		return schedule;
	}
}