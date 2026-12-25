package io.github.coderodde.graph;

/**
 * This record implements an undirected graph edge.
 */
public record GraphEdge(GraphNode u, GraphNode v) {
    
    @Override
    public int hashCode() {
        return u.hashCode() ^ v.hashCode();
    }
    
    @Override
    public boolean equals(Object object) {
        if (object instanceof GraphEdge otherEdge) {
            
            int index1 = otherEdge.u.hashCode();
            int index2 = otherEdge.v.hashCode();
            
            if (index1 == u.hashCode() && index2 == v.hashCode()) {
                return true;
            }
            
            if (index2 == u.hashCode() && index1 == v.hashCode()) {
                return true;
            }
        }
        
        return false;
    }
    
    public double getWeight() {
        return u.getWeightTo(v);
    }
}
