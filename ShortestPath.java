package com.lasya.graph.algorithms;

import com.lasya.graph.model.Graph;

import java.util.*;

public final class ShortestPath {

    public static <T> List<T> shortestPathUnweighted(Graph<T> g, T start, T goal) {
        Objects.requireNonNull(g);
        if (start == null || goal == null) return List.of();
        if (start.equals(goal)) return List.of(start);

        Map<T, T> parent = BFS.parents(g, start);
        if (!parent.containsKey(goal)) return List.of();

        ArrayList<T> path = new ArrayList<>();
        for (T cur = goal; cur != null; cur = parent.get(cur)) path.add(cur);
        Collections.reverse(path);
        return path;
    }

    private ShortestPath() {}
}
