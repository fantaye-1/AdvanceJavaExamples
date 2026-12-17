package com.cognixia.jump.advancejava.files;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class WriteFileTest {

	@TempDir
	Path tempDir;

	@Test
	void writtenLinesReadBackInOrder() throws IOException {
		String path = tempDir.resolve("out.txt").toString();
		WriteFile.writeLines(path, List.of("one", "two", "three"));

		assertEquals(List.of("one", "two", "three"), ReadFile.readLines(path));
	}

	@Test
	void writeReplacesExistingContent() throws IOException {
		String path = tempDir.resolve("out.txt").toString();
		WriteFile.writeLines(path, List.of("old", "stuff"));
		WriteFile.writeLines(path, List.of("new"));

		assertEquals(List.of("new"), ReadFile.readLines(path));
	}

	@Test
	void appendKeepsExistingContent() throws IOException {
		String path = tempDir.resolve("out.txt").toString();
		WriteFile.writeLines(path, List.of("first"));
		WriteFile.appendLines(path, List.of("second", "third"));

		assertEquals(List.of("first", "second", "third"), ReadFile.readLines(path));
	}

	@Test
	void appendCreatesMissingFile() throws IOException {
		String path = tempDir.resolve("fresh.txt").toString();
		WriteFile.appendLines(path, List.of("hello"));

		assertEquals(List.of("hello"), ReadFile.readLines(path));
	}

	@Test
	void createsMissingParentDirectories() throws IOException {
		Path file = tempDir.resolve("dir1").resolve("nested").resolve("newFile.txt");
		WriteFile.writeLines(file.toString(), List.of("made it"));

		assertTrue(Files.isDirectory(file.getParent()));
		assertEquals(List.of("made it"), ReadFile.readLines(file.toString()));
	}

	@Test
	void emptyListGivesEmptyFile() throws IOException {
		Path file = tempDir.resolve("empty.txt");
		WriteFile.writeLines(file.toString(), List.of());

		assertTrue(Files.exists(file));
		assertEquals(0, Files.size(file));
	}

	@Test
	void failsWhenParentIsAFile() throws IOException {
		Path blocker = Files.createFile(tempDir.resolve("blocker"));
		String path = blocker.resolve("child.txt").toString();

		assertThrows(IOException.class, () -> WriteFile.writeLines(path, List.of("x")));
	}
}
