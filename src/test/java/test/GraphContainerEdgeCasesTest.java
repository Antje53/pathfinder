package test;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleWeightedGraph;
import org.junit.jupiter.api.Test;
import software.ulpgc.pathfinder.GraphContainer;

import static org.junit.jupiter.api.Assertions.*;

public class GraphContainerEdgeCasesTest {

	@Test
	void weightWithUnknownVertexThrows() {
		GraphContainer container = new GraphContainer(disconnectedGraph());
		assertThrows(IllegalArgumentException.class, () -> container.pathWeightBetween("A", "Z"));
	}

	@Test
	void shortestPathWithoutConnectionThrows() {
		GraphContainer container = new GraphContainer(disconnectedGraph());
		assertThrows(IllegalArgumentException.class, () -> container.shortestPathBetween("A", "C"));
	}

	@Test
	void weightWithoutConnectionThrows() {
		GraphContainer container = new GraphContainer(disconnectedGraph());
		assertThrows(IllegalArgumentException.class, () -> container.pathWeightBetween("A", "C"));
	}

	private Graph<String, DefaultEdge> disconnectedGraph() {
		Graph<String, DefaultEdge> graph = new SimpleWeightedGraph<>(DefaultEdge.class);
		graph.addVertex("A");
		graph.addVertex("B");
		graph.addVertex("C");
		graph.addVertex("D");
		graph.addEdge("A", "B");
		graph.addEdge("C", "D");
		graph.setEdgeWeight("A", "B", 1.0);
		graph.setEdgeWeight("C", "D", 1.0);
		return graph;
	}
}