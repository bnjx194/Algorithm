package io;

import model.Assignment;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileDataLoader extends DataLoader {

	private final String filePath;

	public FileDataLoader(String filePath) {
		if (filePath == null || filePath.isBlank())
			throw new IllegalArgumentException("File path must not be blank.");
		this.filePath = filePath.trim();
	}

	@Override
	public String getSourceDescription() {
		return filePath;
	}

	@Override
	protected List<Assignment> loadData() {
		List<Assignment> list = new ArrayList<>();
		File file = new File(filePath);

		if (!file.exists())
			throw new RuntimeException("File not found: " + filePath);
		if (!file.canRead())
			throw new RuntimeException("Cannot read file (permission denied): " + filePath);

		int lineNumber = 0;
		int idCounter = 1;
		boolean headerSkipped = false;

		try (BufferedReader br = new BufferedReader(new FileReader(file))) {
			String line;

			while ((line = br.readLine()) != null) {
				lineNumber++;
				line = line.trim();

				if (line.isEmpty() || line.startsWith("#"))
					continue;
				if (!headerSkipped) {
					headerSkipped = true;
					continue;
				}

				String[] parts = line.split("\\|", -1);

				if (parts.length < 4) {
					System.err.println("[FileDataLoader] Line " + lineNumber + " skipped (need 4 columns): " + line);
					continue;
				}

				try {
					String name = parts[0].trim();
					String courseCode = parts[1].trim();
					int deadline = Integer.parseInt(parts[2].trim());
					double marks = Double.parseDouble(parts[3].trim());

					validate(name, deadline, marks);

					String id = String.format("A%02d", idCounter++);
					list.add(new Assignment(id, name, courseCode, deadline, marks));

				} catch (NumberFormatException e) {
					System.err.println("[FileDataLoader] Line " + lineNumber + " skipped (bad number): " + line);
				} catch (IllegalArgumentException e) {
					System.err.println("[FileDataLoader] Line " + lineNumber + " skipped (" + e.getMessage() + ")");
				}
			}

		} catch (IOException e) {
			throw new RuntimeException("Error reading file at line " + lineNumber + ": " + e.getMessage(), e);
		}

		return list;
	}
}
