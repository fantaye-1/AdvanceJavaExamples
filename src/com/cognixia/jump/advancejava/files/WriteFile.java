package com.cognixia.jump.advancejava.files;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * Writes text files line by line with a {@link BufferedWriter}.
 * Missing parent directories are created first, so a path like
 * {@code resources/dir1/newFile.txt} works even if {@code dir1} doesn't exist yet.
 */
public class WriteFile {

	/** Replaces the file's contents with {@code lines}, one per line. */
	public static void writeLines(String path, List<String> lines) throws IOException {
		write(path, lines, false);
	}

	/** Adds {@code lines} to the end of the file, creating it if needed. */
	public static void appendLines(String path, List<String> lines) throws IOException {
		write(path, lines, true);
	}

	private static void write(String path, List<String> lines, boolean append) throws IOException {
		File file = new File(path);
		File parent = file.getAbsoluteFile().getParentFile();
		if (parent != null && !parent.isDirectory() && !parent.mkdirs()) {
			throw new IOException("Could not create directory " + parent);
		}
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, append))) {
			for (String line : lines) {
				writer.write(line);
				writer.newLine();
			}
		}
	}

	public static void main(String[] args) {
		String path = args.length > 0 ? args[0] : "resources/dir1/newFile.txt";
		try {
			writeLines(path, List.of("first line", "second line"));
			appendLines(path, List.of("appended line"));
			System.out.println("Wrote " + path + ":");
			for (String line : ReadFile.readLines(path)) {
				System.out.println(line);
			}
		} catch (IOException e) {
			System.err.println("Could not write " + path + ": " + e.getMessage());
		}
	}

}
