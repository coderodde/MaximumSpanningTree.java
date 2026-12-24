package io.github.coderodde.graph;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Implements the undirected graph node.
 */
public class GraphNode {

    private final int id;
    private final Map<GraphNode, Double> neighbors = new HashMap<>();
    
    public GraphNode(int id) {
        this.id = id;
    }
    
    public void addNeighbor(GraphNode neighbor, double weight) {
        neighbors.put(Objects.requireNonNull(neighbor), weight);
        
        neighbor.neighbors.put(this, weight);
    }
    
    public double getWeightTo(GraphNode neighbor) {
        return neighbors.get(neighbor);
    }
    
    public Set<GraphNode> getNeighbors() {
        return Collections.unmodifiableSet(neighbors.keySet());
    }
    
    @Override
    public int hashCode() {
        return id;
    }
    
    @Override
    public boolean equals(Object object) {
        if (object instanceof GraphNode otherNode) {
            return id == otherNode.id;
        }
        
        return false;
    }
}
