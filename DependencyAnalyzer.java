package com.lasya.graph.analysis;

import com.lasya.graph.algorithms.CycleDetector;
import com.lasya.graph.algorithms.TopologicalSort;
import com.lasya.graph.model.Graph;

import java.util.List;
import java.util.Objects;

public final class DependencyAnalyzer {

    public static <T> List<T> computeExecutionOrder(Graph<T> dependencyGraph) {
        Objects.requireNonNull(dependencyGraph);
        if (!dependencyGraph.isDirected()) {
            throw new IllegalArgumentException("Dependency graph must be directed");
        }

        if (CycleDetector.hasCycleDirected(dependencyGraph)) {
            throw new IllegalStateException("Dependency cycle detected; cannot compute valid execution order");
        }
        return TopologicalSort.kahn(dependencyGraph);
    }

    private DependencyAnalyzer() {}
}
