package com.lasya.graph;

import com.lasya.graph.analysis.DependencyAnalyzer;
import com.lasya.graph.model.Graph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DependencyAnalyzerTest {

    @Test
    void dependency_cycle_detected() {
        Graph<String> g = new Graph<>(true);
        g.addEdge("A", "B");
        g.addEdge("B", "C");
        g.addEdge("C", "A");

        assertThrows(IllegalStateException.class, () -> DependencyAnalyzer.computeExecutionOrder(g));
    }

    @Test
    void requires_directed_graph() {
        Graph<String> g = new Graph<>(false);
        g.addEdge("A", "B");
        assertThrows(IllegalArgumentException.class, () -> DependencyAnalyzer.computeExecutionOrder(g));
    }
}
