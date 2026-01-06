package com.lasya.graph.algorithms;

import com.lasya.graph.model.Graph;
import com.lasya.graph.model.Edge;

import java.util.*;

public final class TopologicalSort {

    public static <T> List<T> kahn(Graph<T> g) {
        Objects.requireNonNull(g);

        Map<T, Integer> indeg = new HashMap<>();
        for (T n : g.nodes()) indeg.put(n, 0);

        for (T u : g.nodes()) {
            for (Edge<T> e : g.neighbors(u)) {
                indeg.put(e.to(), indeg.getOrDefault(e.to(), 0) + 1);
            }
        }

        ArrayDeque<T> q = new ArrayDeque<>();
        for (var entry : indeg.entrySet()) {
            if (entry.getValue() == 0) q.add(entry.getKey());
        }

        List<T> order = new ArrayList<>();
        while (!q.isEmpty()) {
            T u = q.poll();
            order.add(u);
            for (Edge<T> e : g.neighbors(u)) {
                T v = e.to();
                indeg.put(v, indeg.get(v) - 1);
                if (indeg.get(v) == 0) q.add(v);
            }
        }

        if (order.size() != g.nodes().size()) {
            throw new IllegalStateException("Cycle detected: topological order not possible");
        }
        return order;
    }

    private TopologicalSort() {}
}
