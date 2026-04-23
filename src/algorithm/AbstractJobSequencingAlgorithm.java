package algorithm;

import model.Schedulable;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractJobSequencingAlgorithm implements JobSequencingAlgorithm {

	protected final String name;
	protected final String description;
	protected final String timeComplexity;
	protected final String dataStructureUsed;

	protected AbstractJobSequencingAlgorithm(String name, String description, String timeComplexity,
			String dataStructureUsed) {
		this.name = name;
		this.description = description;
		this.timeComplexity = timeComplexity;
		this.dataStructureUsed = dataStructureUsed;
	}

	@Override
	public final ScheduleResult run(List<? extends Schedulable> jobs) {
		if (jobs == null || jobs.isEmpty()) {
			return new ScheduleResult(name, timeComplexity, dataStructureUsed, new ArrayList<>(), new ArrayList<>(),
					0.0, 0L);
		}
		long start = System.nanoTime();
		ScheduleResult raw = schedule(jobs);
		long elapsed = System.nanoTime() - start;

		return new ScheduleResult(raw.getAlgorithmName(), raw.getTimeComplexity(), raw.getDataStructureUsed(),
				raw.getScheduledJobs(), raw.getSkippedJobs(), raw.getTotalMarks(), elapsed);
	}

	protected abstract ScheduleResult schedule(List<? extends Schedulable> jobs);

	@Override
	public String getName() {
		return name;
	}

	@Override
	public String getDescription() {
		return description;
	}

	@Override
	public String getTimeComplexity() {
		return timeComplexity;
	}

	@Override
	public String getDataStructureUsed() {
		return dataStructureUsed;
	}

	protected int maxDeadline(List<? extends Schedulable> jobs) {
		int max = 0;
		for (Schedulable job : jobs) {
			if (job.getDeadline() > max)
				max = job.getDeadline();
		}
		return max;
	}

	protected List<Schedulable> findSkipped(List<? extends Schedulable> allJobs, List<Schedulable> scheduled) {
		List<Schedulable> skipped = new ArrayList<>();
		for (Schedulable job : allJobs) {
			boolean found = false;
			for (Schedulable s : scheduled) {
				if (s.getId().equals(job.getId())) {
					found = true;
					break;
				}
			}
			if (!found)
				skipped.add(job);
		}
		return skipped;
	}
}
