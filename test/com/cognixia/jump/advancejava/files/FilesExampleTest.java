package com.cognixia.jump.advancejava.files;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.cognixia.jump.advancejava.files.FilesExample.Outcome;

class FilesExampleTest {

	@TempDir
	Path tempDir;

	@Test
	void ensureFileCreatesMissingFile() throws IOException {
		File file = tempDir.resolve("temp.txt").toFile();

		assertEquals(Outcome.CREATED, FilesExample.ensureFile(file));
		assertTrue(file.isFile());
	}

	@Test
	void ensureFileCreatesMissingParentDirectories() throws IOException {
		File file = tempDir.resolve("x").resolve("y").resolve("temp.txt").toFile();

		assertEquals(Outcome.CREATED, FilesExample.ensureFile(file));
		assertTrue(file.isFile());
	}

	@Test
	void ensureFileLeavesExistingFileAlone() throws IOException {
		Path path = tempDir.resolve("temp.txt");
		Files.write(path, List.of("keep me"));

		assertEquals(Outcome.ALREADY_EXISTS, FilesExample.ensureFile(path.toFile()));
		assertEquals(List.of("keep me"), Files.readAllLines(path));
	}

	@Test
	void ensureFileRejectsDirectory() {
		assertThrows(IOException.class, () -> FilesExample.ensureFile(tempDir.toFile()));
	}

	@Test
	void ensureDirectoryCreatesMissingDirectoryAndParents() throws IOException {
		File dir = tempDir.resolve("a").resolve("b").toFile();

		assertEquals(Outcome.CREATED, FilesExample.ensureDirectory(dir));
		assertTrue(dir.isDirectory());
	}

	@Test
	void ensureDirectoryReportsExistingDirectory() throws IOException {
		File dir = Files.createDirectory(tempDir.resolve("temp")).toFile();

		assertEquals(Outcome.ALREADY_EXISTS, FilesExample.ensureDirectory(dir));
	}

	@Test
	void ensureDirectoryRejectsExistingFile() throws IOException {
		File file = Files.createFile(tempDir.resolve("temp")).toFile();

		assertThrows(IOException.class, () -> FilesExample.ensureDirectory(file));
	}
}
