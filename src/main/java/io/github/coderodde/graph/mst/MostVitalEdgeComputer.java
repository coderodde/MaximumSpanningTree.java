package io.github.coderodde.graph.mst;

import io.github.coderodde.graph.GraphEdge;
import io.github.coderodde.graph.GraphNode;
import io.github.coderodde.graph.GraphUtils;
import static io.github.coderodde.graph.GraphUtils.getEdgeList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

/**
 *
 */
public final class MostVitalEdgeComputer {
    
    public static GraphEdge findMostVitalEdge(
            List<GraphNode> graph,
            List<GraphEdge> tree) {
        
        Objects.requireNonNull(graph);
        Objects.requireNonNull(tree);
        
        int n = graph.size();
        
        if (tree.size() < n - 1) {
            throw new IllegalArgumentException("The graph is disconnected.");
        }
        
        List<GraphEdge> bridges = findBridges(graph);
        
        if (!bridges.isEmpty()) {
            return choose(bridges);
        }
        
        Map<GraphEdge, Object> r = new HashMap<>(tree.size());
        Map<GraphEdge, Double> w = new HashMap<>(tree.size());
        
        for (GraphEdge e : tree) {
            r.put(e, null);
            w.put(e, Double.POSITIVE_INFINITY);
        }
        
        Set<GraphEdge> allEdgeSet = getEdgeList(graph);
        
        allEdgeSet.removeAll(tree);
        
        List<GraphEdge> allEdgeList = new ArrayList<>(allEdgeSet);
        
        allEdgeList.sort((a, b) -> {
            return Double.compare(a.getWeight(), 
                                  b.getWeight());
        });
        
        for (GraphNode v : graph) {
            DisjointSet<GraphNode> set = new DisjointSet<>();
            
        }
        
        return null;
    }
    
    private static GraphEdge choose(List<GraphEdge> edges) {
        return edges.get(new Random().nextInt(edges.size()));
    }
}
