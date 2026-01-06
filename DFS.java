package com.lasya.graph.algorithms;

import com.lasya.graph.model.Graph;
import com.lasya.graph.model.Edge;

import java.util.*;

public final class DFS {

    public static <T> List<T> preorder(Graph<T> g, T start) {
        Objects.requireNonNull(g);
        List<T> order = new ArrayList<>();
        if (start == null) return order;

        Set<T> visited = new HashSet<>();
        dfs(g, start, visited, order);
        return order;
    }

    private static <T> void dfs(Graph<T> g, T node, Set<T> visited, List<T> order) {
        visited.add(node);
        order.add(node);
        for (Edge<T> e : g.neighbors(node)) {
            if (!visited.contains(e.to())) dfs(g, e.to(), visited, order);
        }
    }

    private DFS() {}
}
