package io;

import model.Assignment;
import java.util.List;

public abstract class DataLoader {

	public final List<Assignment> load() {
		return loadData();
	}

	protected abstract List<Assignment> loadData();

	public abstract String getSourceDescription();

	protected void validate(String name, int deadline, double marks) {
		if (name == null || name.isBlank())
			throw new IllegalArgumentException("Name must not be blank.");
		if (deadline < 1)
			throw new IllegalArgumentException("Deadline must be >= 1. Got: " + deadline);
		if (marks < 0)
			throw new IllegalArgumentException("Marks must be >= 0. Got: " + marks);
	}
}
