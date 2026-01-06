package com.lasya.graph.algorithms;

import com.lasya.graph.model.Graph;
import com.lasya.graph.model.Edge;

import java.util.*;

public final class BFS {

    public static <T> Set<T> reachable(Graph<T> g, T start) {
        Objects.requireNonNull(g);
        Set<T> visited = new HashSet<>();
        if (start == null) return visited;

        ArrayDeque<T> q = new ArrayDeque<>();
        q.add(start);
        visited.add(start);

        while (!q.isEmpty()) {
            T cur = q.poll();
            for (Edge<T> e : g.neighbors(cur)) {
                if (visited.add(e.to())) {
                    q.add(e.to());
                }
            }
        }
        return visited;
    }

    public static <T> Map<T, T> parents(Graph<T> g, T start) {
        Objects.requireNonNull(g);
        Map<T, T> parent = new HashMap<>();
        Set<T> visited = new HashSet<>();
        ArrayDeque<T> q = new ArrayDeque<>();

        if (start == null) return parent;

        q.add(start);
        visited.add(start);
        parent.put(start, null);

        while (!q.isEmpty()) {
            T cur = q.poll();
            for (Edge<T> e : g.neighbors(cur)) {
                if (!visited.contains(e.to())) {
                    visited.add(e.to());
                    parent.put(e.to(), cur);
                    q.add(e.to());
                }
            }
        }
        return parent;
    }

    private BFS() {}
}
