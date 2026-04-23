package io;

import model.Assignment;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomDataLoader extends DataLoader {

	private static final double[] MARKS_OPTIONS = { 10, 15, 20, 25, 30, 35, 40 };

	private static final String[] COURSE_CODES = { "UECS2083", "UECS2453", "UECS2033", "UCCD2044", "UEME2123" };

	private final int count;
	private final int deadlineMin;
	private final int deadlineMax;

	public RandomDataLoader(int count, int deadlineMin, int deadlineMax) {
		validateRanges(count, deadlineMin, deadlineMax);
		this.count = count;
		this.deadlineMin = deadlineMin;
		this.deadlineMax = deadlineMax;
	}

	@Override
	public String getSourceDescription() {
		return "Random [count=" + count + ", deadline=" + deadlineMin + "-" + deadlineMax + "]";
	}

	@Override
	protected List<Assignment> loadData() {
		Random rng = new Random();
		List<Assignment> list = new ArrayList<>();

		for (int i = 1; i <= count; i++) {
			String id = String.format("A%02d", i);
			String name = "Assignment " + i;
			String courseCode = COURSE_CODES[rng.nextInt(COURSE_CODES.length)];
			int deadline = deadlineMin + rng.nextInt(deadlineMax - deadlineMin + 1);
			double marks = MARKS_OPTIONS[rng.nextInt(MARKS_OPTIONS.length)];

			list.add(new Assignment(id, name, courseCode, deadline, marks));
		}

		return list;
	}

	private void validateRanges(int count, int deadlineMin, int deadlineMax) {
		if (count < 1)
			throw new IllegalArgumentException("Count must be >= 1. Got: " + count);
		if (deadlineMin < 1)
			throw new IllegalArgumentException("Deadline min must be >= 1. Got: " + deadlineMin);
		if (deadlineMax < deadlineMin)
			throw new IllegalArgumentException(
					"Deadline max (" + deadlineMax + ") must be >= deadline min (" + deadlineMin + ").");
	}
}
