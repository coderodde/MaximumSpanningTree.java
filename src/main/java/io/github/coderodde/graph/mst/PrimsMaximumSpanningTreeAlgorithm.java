package io.github.coderodde.graph.mst;

import io.github.coderodde.graph.GraphEdge;
import io.github.coderodde.graph.GraphNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Random;
import java.util.Set;

/**
 * 
 */
public final class PrimsMaximumSpanningTreeAlgorithm {
    
    public List<GraphEdge> compute(List<GraphNode> nodeList) {
        if (Objects.requireNonNull(nodeList).isEmpty()) {
            return List.of();
        }
        
        List<GraphNode> fullGraphList = expand(nodeList);
        
        Queue<HeapEntry>          unexplored  = new PriorityQueue<>();
        Set<GraphNode>            explored    = new HashSet<>();
        Map<GraphNode, Double>    cost        = new HashMap<>();
        Map<GraphNode, GraphEdge> edges       = new HashMap<>();
        
        GraphNode sourceNode = choose(fullGraphList);
        
        unexplored.add(new HeapEntry(0.0, sourceNode));
        cost.put(sourceNode, 0.0);
        
        while (!unexplored.isEmpty()) {
            GraphNode currentNode = unexplored.remove().node;
            
            if (!explored.add(currentNode)) {
                continue;
            }
            
            for (GraphNode neighborNode : currentNode.getNeighbors()) {
                if (explored.contains(neighborNode)) {
                    continue;
                }
                
                double weight = currentNode.getWeightTo(neighborNode);
                
                if (!cost.containsKey(neighborNode) ||
                    weight > cost.get(neighborNode)) {
                    
                    cost.put(neighborNode, weight);
                    
                    edges.put(neighborNode, new GraphEdge(currentNode,
                                                          neighborNode));
                    
                    unexplored.add(new HeapEntry(weight, neighborNode));
                }
            }
        }
        
        List<GraphEdge> resultEdges = new ArrayList<>();
        
        for (GraphNode node : fullGraphList) {
            if (edges.containsKey(node)) {
                resultEdges.add(edges.get(node));
            }
        }
        
        return resultEdges;
    }
    
    private static List<GraphNode> expand(List<GraphNode> nodeList) {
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

    private GraphNode choose(List<GraphNode> fullGraphList) {
        return fullGraphList.get(new Random().nextInt(fullGraphList.size()));
    }
    
    private record HeapEntry(double cost,
                             GraphNode node) implements Comparable<HeapEntry> {

        @Override
        public int compareTo(HeapEntry o) {
            return Double.compare(o.cost, cost);
        }
    }
}
