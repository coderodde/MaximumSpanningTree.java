package io.github.coderodde.graph.mst;

import io.github.coderodde.graph.GraphEdge;
import io.github.coderodde.graph.GraphNode;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrimsMaximumSpanningTreeAlgorithmTest {

    private static final double DELTA = 1e-9;

    private final PrimsAlgorithm algorithm =
            new PrimsAlgorithm();

    @Test
    void testEmptyGraph() {
        assertTrue(algorithm.computeMaximumSpanningTree(List.of()).isEmpty());
    }

    @Test
    void testNullGraph() {
        assertThrows(NullPointerException.class,
                     () -> algorithm.computeMaximumSpanningTree(null));
    }

    @Test
    void testSingleNode() {
        GraphNode a = new GraphNode(0);

        assertTrue(algorithm.computeMaximumSpanningTree(List.of(a)).isEmpty());
    }

    @Test
    void testSinglePositiveEdge() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);

        connect(a, b, 5.0);

        assertTree(List.of(a, b), 1, 5.0);
    }

    @Test
    void testSingleNegativeEdge() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);

        connect(a, b, -5.0);

        assertTree(List.of(a, b), 1, -5.0);
    }

    @Test
    void testPositiveTriangle() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);
        GraphNode c = new GraphNode(2);

        connect(a, b, 1.0);
        connect(b, c, 2.0);
        connect(c, a, 3.0);

        assertTree(List.of(a, b, c), 2, 5.0);
    }

    @Test
    void testNegativeTriangle() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);
        GraphNode c = new GraphNode(2);

        connect(a, b, -1.0);
        connect(b, c, -2.0);
        connect(c, a, -3.0);

        assertTree(List.of(a, b, c), 2, -3.0);
    }

    @Test
    void testMixedWeights() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);
        GraphNode c = new GraphNode(2);
        GraphNode d = new GraphNode(3);

        connect(a, b, 10.0);
        connect(a, c, -2.0);
        connect(a, d, -8.0);
        connect(b, c, 5.0);
        connect(b, d, -3.0);
        connect(c, d, -1.0);

        assertTree(List.of(a, b, c, d), 3, 14.0);
    }

    @Test
    void testZeroWeights() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);
        GraphNode c = new GraphNode(2);

        connect(a, b, 0.0);
        connect(b, c, 0.0);
        connect(c, a, 0.0);

        assertTree(List.of(a, b, c), 2, 0.0);
    }

    @Test
    void testEqualWeights() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);
        GraphNode c = new GraphNode(2);
        GraphNode d = new GraphNode(3);

        connect(a, b, 7.0);
        connect(a, c, 7.0);
        connect(a, d, 7.0);
        connect(b, c, 7.0);
        connect(b, d, 7.0);
        connect(c, d, 7.0);

        assertTree(List.of(a, b, c, d), 3, 21.0);
    }

    @Test
    void testGraphAlreadyTree() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);
        GraphNode c = new GraphNode(2);
        GraphNode d = new GraphNode(3);

        connect(a, b, 3.0);
        connect(b, c, -7.0);
        connect(c, d, 2.0);

        assertTree(List.of(a, b, c, d), 3, -2.0);
    }

    @Test
    void testFractionalWeights() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);
        GraphNode c = new GraphNode(2);

        connect(a, b, 0.1);
        connect(b, c, 0.2);
        connect(c, a, 0.3);

        assertTree(List.of(a, b, c), 2, 0.5);
    }

    @Test
    void testCompleteGraph() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);
        GraphNode c = new GraphNode(2);
        GraphNode d = new GraphNode(3);

        connect(a, b, 1.0);
        connect(a, c, 2.0);
        connect(a, d, 3.0);
        connect(b, c, 4.0);
        connect(b, d, 5.0);
        connect(c, d, 6.0);

        assertTree(List.of(a, b, c, d), 3, 14.0);
    }

    @Test
    void testGraphExpansion() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);
        GraphNode c = new GraphNode(2);

        connect(a, b, 4.0);
        connect(b, c, 5.0);
        connect(c, a, 1.0);

        assertTree(List.of(a), 2, 9.0);
    }

    @Test
    void testRepeatedInvocations() {
        GraphNode a = new GraphNode(0);
        GraphNode b = new GraphNode(1);
        GraphNode c = new GraphNode(2);

        connect(a, b, 1.0);
        connect(b, c, 2.0);
        connect(c, a, 3.0);

        List<GraphNode> nodes = List.of(a, b, c);

        for (int i = 0; i < 100; ++i) {
            assertTree(nodes, 2, 5.0);
        }
    }
    
    private void assertTree(List<GraphNode> nodes,
                            int expectedEdgeCount,
                            double expectedWeight) {
        List<GraphEdge> tree = algorithm.computeMaximumSpanningTree(nodes);

        assertEquals(expectedEdgeCount, tree.size());

        double actualWeight = 0.0;

        for (GraphEdge edge : tree) {
            actualWeight += edge.getWeight();
        }

        assertEquals(expectedWeight, actualWeight, DELTA);
    }

    private static void connect(GraphNode a,
                                GraphNode b,
                                double weight) {
        a.addNeighbor(b, weight);
        b.addNeighbor(a, weight);
    }
}