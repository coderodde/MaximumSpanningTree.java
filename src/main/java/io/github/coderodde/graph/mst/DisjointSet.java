package io.github.coderodde.graph.mst;

import java.util.HashMap;
import java.util.Map;

/**
 * This class implements the 
 * <a href="https://en.wikipedia.org/wiki/Disjoint-set_data_structure">
 * disjoint-set data structure</a>.
 * 
 * @param <E> the satellite data type.
 */
public final class DisjointSet<E> {

    private final Map<E, DisjointSetNode<E>> disjointSetMap = new HashMap<>();

    /**
     * The disjoint set root finder.
     */
    private final AbstractDisjointSetRootFinder<E> disjointSetRootFinder;

    /**
     * The disjoint set operation provider.
     */
    private final AbstractDisjointSetUnionComputer<E> disjointSetUnionComputer;

    /**
     * Constructs a disjoint-set data structure with specific operation 
     * implementations. 
     */
    public DisjointSet() {

        this.disjointSetRootFinder = new DisjointSetPathSplittingNodeFinder<>();
        this.disjointSetUnionComputer = new DisjointSetUnionByRankComputer<>();
    }

    /**
     * Finds the root of the tree to which {@code item} belongs to.
     * 
     * @param item the target item.
     * @return the root of the tree to which {@code item} belongs to.
     */
    public E find(E item) {
        return disjointSetRootFinder.find(item);
    }

    /**
     * Unites the two trees into one, unless the two items already belong to the
     * same tree.
     * 
     * @param item1 the first item.
     * @param item2 the second item.
     */
    public void union(E item1, E item2) {
        disjointSetUnionComputer.union(item1, item2);
    }

    DisjointSetNode<E> find(DisjointSetNode<E> node) {
        if (node == node.getParent()) {
            return node;
        }

        return find(node.getParent());
    }

    DisjointSetNode<E> getNode(E item) {
        DisjointSetNode<E> node = disjointSetMap.get(item);

        if (node == null) {
            node = new DisjointSetNode<E>(item);
            disjointSetMap.put(item, node);
        }

        return node;
    }
}

/**
 * This class implements the nodes of the disjoint-set data structures.
 * 
 * @param <E> the satellite data type.
 *
 * @author Rodion "rodde" Efremov
 * @version 1.6 (Sep 4, 2021)
 * @since 1.6 (Sep 4, 2021)
 */
final class DisjointSetNode<E> {

    /**
     * The actual item being held.
     */
    private final E item;

    /**
     * The parent node of this node.
     */
    private DisjointSetNode<E> parent;

    /**
     * The rank of this node. The rank of a node is its maximum height from any
     * leaf node.
     */
    private int rank;

    public DisjointSetNode(E item) {
        this.item = item;;
        this.parent = this; 
    }

    public E getItem() {
        return item;
    }

    public DisjointSetNode<E> getParent() {
        return parent;
    }

    public int getRank() {
        return rank;
    }

    @Override
    public String toString() {
        return "[" + item + "]";
    }

    void setParent(DisjointSetNode<E> parent) {
        this.parent = parent;
    }

    void setRank(int rank) {
        this.rank = rank;
    }
}

abstract class AbstractDisjointSetRootFinder<E> {

    DisjointSet<E> ownerDisjointSet;

    /**
     * If {@code item} belongs to a tree, returns the root of that three. 
     * Otherwise, a trivial, empty tree {@code T} is created, and {@code item} 
     * is added to {@code T}.
     * 
     * @param item the query item.
     * @return the root of the tree to which {@code item} belongs to.
     */
    public abstract E find(E item);
}

/**
 * This abstract class defines the API for the union computer algorithms in a 
 * disjoint-set data structure.
 * 
 * @param <E> the satellite date type.
 *
 * @author Rodion "rodde" Efremov
 * @version 1.6 (Sep 5, 2021)
 * @since 1.6 (Sep 5, 2021)
 */
abstract class AbstractDisjointSetUnionComputer<E> {

    DisjointSet<E> ownerDisjointSet;

    /**
     * If both {@code item1} and {@code item2} belong to the same tree, does 
     * nothing. Otherwise, unites the two into a single tree.
     * 
     * @param item1 the first item.
     * @param item2 the second item;
     */
    public abstract void union(E item1, E item2);
}

final class DisjointSetPathSplittingNodeFinder<E>
extends AbstractDisjointSetRootFinder<E> {

    @Override
    public E find(E item) {
        DisjointSetNode<E> node =
                ownerDisjointSet.find(ownerDisjointSet.getNode(item));

        while (node.getParent() != node) {
            DisjointSetNode<E> parent = node.getParent();
            node.setParent(parent.getParent());
            node = parent;
        }

        return node.getItem();
    }
}

/**
 * This class implements the union operation by rank.
 * 
 * @param <E> the satellite data type.
 * 
 * @author Rodion "rodde" Efremov
 * @version 1.6 (Sep 5, 2021)
 * @since 1.6 (Sep 5, 2021)
 */
final class DisjointSetUnionByRankComputer<E> 
extends AbstractDisjointSetUnionComputer<E> {
    
    /**
     * {@inheritDoc }
     */
    @Override
    public void union(E item1, E item2) {
        DisjointSetNode<E> node1 = 
                ownerDisjointSet.find(ownerDisjointSet.getNode(item1));

        DisjointSetNode<E> node2 = 
                ownerDisjointSet.find(ownerDisjointSet.getNode(item2));

        if (node1 == node2) {
            return;
        }

        if (node1.getRank() < node2.getRank()) {
            DisjointSetNode<E> tempNode = node1;
            node1 = node2;
            node2 = tempNode;
        }

        node2.setParent(node1);

        if (node1.getRank() == node2.getRank()) {
            node1.setRank(node1.getRank() + 1);
        }
    }
}

