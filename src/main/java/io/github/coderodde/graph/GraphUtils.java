package io.github.coderodde.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 *
 */
public final class GraphUtils {
    
    private GraphUtils() {}
    
    public static List<GraphNode> expand(List<GraphNode> nodeList) {
        Objects.requireNonNull(nodeList);
        
        Deque<GraphNode> frontier = new ArrayDeque<>(nodeList);
        Set<GraphNode> visitedSet = new HashSet<>();
        
        while (!frontier.isEmpty()) {
            GraphNode currentNode = frontier.removeFirst();
            visitedSet.add(currentNode);
            
            for (GraphNode neighborNode : currentNode.getNeighbors()) {
                if (!visitedSet.contains(neighborNode)) {
                    frontier.addLast(neighborNode);
                }
            }
        }
        
        return new ArrayList<>(visitedSet);
    }
    
    public static Set<GraphEdge> getEdgeList(List<GraphNode> nodeList) {
        nodeList = expand(nodeList);
        
        Set<GraphEdge> edgeSet = new HashSet<>();
        
        for (GraphNode node : nodeList) {
            for (GraphNode neighbor : node.getNeighbors()) {
                edgeSet.add(new GraphEdge(node, neighbor));
            }
        }
        
        return edgeSet;
    }
}
