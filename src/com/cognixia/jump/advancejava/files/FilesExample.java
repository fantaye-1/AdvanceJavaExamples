package com.cognixia.jump.advancejava.files;

import java.io.File;
import java.io.IOException;

/**
 * Basic {@link File} operations: check whether a file exists, create it,
 * print its details and create a directory.
 */
public class FilesExample {

	/** What happened when asked to make sure a file or directory exists. */
	public enum Outcome {
		CREATED, ALREADY_EXISTS
	}

	/**
	 * Creates an empty file at {@code file} (and any missing parent directories)
	 * unless it is already there.
	 *
	 * @throws IOException if the path is an existing directory or the file can't be created
	 */
	public static Outcome ensureFile(File file) throws IOException {
		if (file.isDirectory()) {
			throw new IOException(file + " is a directory, not a file");
		}
		File parent = file.getAbsoluteFile().getParentFile();
		if (parent != null && !parent.isDirectory() && !parent.mkdirs()) {
			throw new IOException("Could not create directory " + parent);
		}
		return file.createNewFile() ? Outcome.CREATED : Outcome.ALREADY_EXISTS;
	}

	/**
	 * Creates the directory {@code dir} (and any missing parents) unless it is already there.
	 *
	 * @throws IOException if the path is an existing file or the directory can't be created
	 */
	public static Outcome ensureDirectory(File dir) throws IOException {
		if (dir.isDirectory()) {
			return Outcome.ALREADY_EXISTS;
		}
		if (dir.exists()) {
			throw new IOException(dir + " is a file, not a directory");
		}
		if (!dir.mkdirs()) {
			throw new IOException("Could not create directory " + dir);
		}
		return Outcome.CREATED;
	}

	public static void main(String[] args) {
		File file = new File(args.length > 0 ? args[0] : "resources/temp.txt");
		File dir = new File(args.length > 1 ? args[1] : "resources/temp");
		try {
			System.out.println("Does file exist? " + file.exists());
			if (ensureFile(file) == Outcome.CREATED) {
				System.out.println("File was created");
			}

			System.out.println("Absolute path: " + file.getAbsolutePath());
			System.out.println("File name: " + file.getName());
			System.out.println("Last modified: " + file.lastModified());

			if (ensureDirectory(dir) == Outcome.CREATED) {
				System.out.println("Directory was created: " + dir);
			} else {
				System.out.println("Directory already exists: " + dir);
			}
			// Writing to a file in a new directory: see WriteFile.
		} catch (IOException e) {
			System.err.println("File example failed: " + e.getMessage());
		}
	}

}
