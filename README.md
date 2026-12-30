# AdvanceJavaExamples

Small Java file-I/O exercises (from the Cognixia JUMP advanced Java module).

| Class | What it shows |
|---|---|
| `FilesExample` | `java.io.File`: check if a file exists, create it, print its path/name/last-modified time, create a directory (defaults: `resources/temp.txt`, `resources/temp`) |
| `ReadFile` | Read a text file line by line with `BufferedReader` (default: `resources/tea.txt`) |
| `ReadChar` | Read a file one character at a time, stopping at the first `K` (default: `resources/temp.txt`) |
| `WriteFile` | Write or append lines with `BufferedWriter`, creating missing folders first (default: `resources/dir1/newFile.txt`) |

The readers and writer use try-with-resources so files are always closed. Every
example accepts an optional file path as the first argument (`FilesExample` also
takes a directory path as the second).

## Requirements

- Java 17+
- Maven 3.8+

## Build and test

```bash
mvn verify
```

Tests (JUnit 5) live in `test/` and cover `ReadFile.readLines`, `ReadChar.readUntil`, `WriteFile` and `FilesExample`.
GitHub Actions runs the same build on every push and pull request.

## Run an example

Run from the project root so the `resources/` paths resolve:

```bash
mvn -q compile
java -cp target/classes com.cognixia.jump.advancejava.files.ReadFile
java -cp target/classes com.cognixia.jump.advancejava.files.ReadChar resources/temp.txt
java -cp target/classes com.cognixia.jump.advancejava.files.WriteFile
java -cp target/classes com.cognixia.jump.advancejava.files.FilesExample
```

In Eclipse, open the project as before (sources are still in `src/`), or import it as a Maven project.
