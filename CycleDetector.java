package com.lasya.graph.algorithms;

import com.lasya.graph.model.Graph;
import com.lasya.graph.model.Edge;

import java.util.*;

public final class CycleDetector {

    public static <T> boolean hasCycleDirected(Graph<T> g) {
        Objects.requireNonNull(g);
        Map<T, Integer> state = new HashMap<>(); // 0=unvisited, 1=visiting, 2=done
        for (T n : g.nodes()) state.put(n, 0);

        for (T n : g.nodes()) {
            if (state.get(n) == 0 && dfsCycle(g, n, state)) return true;
        }
        return false;
    }

    private static <T> boolean dfsCycle(Graph<T> g, T u, Map<T, Integer> state) {
        state.put(u, 1);
        for (Edge<T> e : g.neighbors(u)) {
            T v = e.to();
            int st = state.getOrDefault(v, 0);
            if (st == 1) return true;         // back-edge
            if (st == 0 && dfsCycle(g, v, state)) return true;
        }
        state.put(u, 2);
        return false;
    }

    private CycleDetector() {}
}
