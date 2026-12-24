package io.github.coderodde.graph;

/**
 * This record implements an undirected graph edge.
 */
public record GraphEdge(GraphNode u, GraphNode v) {
    
    public double getWeight() {
        return u.getWeightTo(v);
    }
}
