package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.pathfinder.FileGraphLoader;
import software.ulpgc.pathfinder.GraphContainer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FileGraphLoaderTest {
	@TempDir
	Path tempDir;

	@Test
	void loadsValidFile() throws IOException {
		GraphContainer graph = loaderFor("A,B,1\nB,C,2\nA,C,10\n").load();
		assertEquals(List.of("A", "B", "C"), graph.shortestPathBetween("A", "C"));
		assertEquals(3.0, graph.pathWeightBetween("A", "C"));
	}

	@Test
	void ignoresInvalidLines() throws IOException {
		GraphContainer graph = loaderFor("A,B,1\nlinea-mala\nB,C,abc\nB,C,2\n").load();
		assertEquals(3.0, graph.pathWeightBetween("A", "C"));
	}

	@Test
	void missingFileThrowsIOException() {
		FileGraphLoader loader = new FileGraphLoader(new File("no-existe.csv"));
		assertThrows(IOException.class, loader::load);
	}

	private FileGraphLoader loaderFor(String content) throws IOException {
		Path file = tempDir.resolve("graph.csv");
		Files.writeString(file, content);
		return new FileGraphLoader(file.toFile());
	}
}