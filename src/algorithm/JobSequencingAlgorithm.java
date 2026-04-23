package algorithm;

import model.Schedulable;
import java.util.List;

public interface JobSequencingAlgorithm {

	ScheduleResult run(List<? extends Schedulable> jobs);

	String getName();

	String getDescription();

	String getTimeComplexity();

	String getDataStructureUsed();
}
