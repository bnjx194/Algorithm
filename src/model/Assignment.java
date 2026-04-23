package model;

public class Assignment implements Schedulable, Comparable<Assignment> {

	private final String id;
	private final String name;
	private final String courseCode;
	private final int deadline;
	private final double marks;

	public Assignment(String id, String name, String courseCode, int deadline, double marks) {
		if (id == null || id.isBlank())
			throw new IllegalArgumentException("ID cannot be blank.");
		if (name == null || name.isBlank())
			throw new IllegalArgumentException("Name cannot be blank.");
		if (deadline < 1)
			throw new IllegalArgumentException("Deadline must be >= 1. Got: " + deadline);
		if (marks < 0)
			throw new IllegalArgumentException("Marks must be >= 0. Got: " + marks);

		this.id = id.trim();
		this.name = name.trim();
		this.courseCode = (courseCode == null || courseCode.isBlank()) ? "UNKNOWN" : courseCode.trim();
		this.deadline = deadline;
		this.marks = marks;
	}

	@Override
	public String getId() {
		return id;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public String getCourseCode() {
		return courseCode;
	}

	@Override
	public int getDeadline() {
		return deadline;
	}

	@Override
	public double getMarks() {
		return marks;
	}

	@Override
	public int compareTo(Assignment other) {
		return Integer.compare(this.deadline, other.deadline);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof Assignment))
			return false;
		return id.equals(((Assignment) o).id);
	}

	@Override
	public int hashCode() {
		return id.hashCode();
	}

	@Override
	public String toString() {
		return String.format("[%s] %s | %s | deadline=%d | marks=%.1f", id, name, courseCode, deadline, marks);
	}
}
