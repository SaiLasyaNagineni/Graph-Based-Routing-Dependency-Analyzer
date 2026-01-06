package com.lasya.graph;

import com.lasya.graph.algorithms.*;
import com.lasya.graph.model.Graph;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class GraphAlgorithmsTest {

    @Test
    void bfs_reachability_disconnected() {
        Graph<Integer> g = new Graph<>(false);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addNode(99);

        Set<Integer> r = BFS.reachable(g, 1);
        assertEquals(Set.of(1,2,3), r);
        assertFalse(r.contains(99));
    }

    @Test
    void dfs_preorder_basic() {
        Graph<Integer> g = new Graph<>(true);
        g.addEdge(1, 2);
        g.addEdge(2, 3);

        List<Integer> order = DFS.preorder(g, 1);
        assertEquals(List.of(1,2,3), order);
    }

    @Test
    void topo_sort_valid_order() {
        Graph<String> g = new Graph<>(true);
        g.addEdge("B", "A");
        g.addEdge("C", "A");
        g.addEdge("D", "B");

        List<String> order = TopologicalSort.kahn(g);
        // Validate relative ordering constraints:
        assertTrue(order.indexOf("D") < order.indexOf("B"));
        assertTrue(order.indexOf("B") < order.indexOf("A"));
        assertTrue(order.indexOf("C") < order.indexOf("A"));
    }

    @Test
    void topo_sort_cycle_throws() {
        Graph<Integer> g = new Graph<>(true);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(3, 1);

        assertThrows(IllegalStateException.class, () -> TopologicalSort.kahn(g));
        assertTrue(CycleDetector.hasCycleDirected(g));
    }

    @Test
    void shortest_path_unweighted() {
        Graph<Integer> g = new Graph<>(false);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(3, 4);

        assertEquals(List.of(1,2,3,4), ShortestPath.shortestPathUnweighted(g, 1, 4));
        assertEquals(List.of(), ShortestPath.shortestPathUnweighted(g, 1, 99));
    }
}
