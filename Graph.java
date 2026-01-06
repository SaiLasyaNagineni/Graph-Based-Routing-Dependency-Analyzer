package com.lasya.graph.model;

import java.util.*;

public final class Graph<T> {
    private final boolean directed;
    private final Map<T, List<Edge<T>>> adj = new HashMap<>();

    public Graph(boolean directed) {
        this.directed = directed;
    }

    public boolean isDirected() { return directed; }

    public void addNode(T node) {
        adj.computeIfAbsent(node, k -> new ArrayList<>());
    }

    public void addEdge(T from, T to) {
        addEdge(from, to, 1);
    }

    public void addEdge(T from, T to, int weight) {
        addNode(from);
        addNode(to);
        adj.get(from).add(new Edge<>(to, weight));
        if (!directed) {
            adj.get(to).add(new Edge<>(from, weight));
        }
    }

    public Set<T> nodes() {
        return Collections.unmodifiableSet(adj.keySet());
    }

    public List<Edge<T>> neighbors(T node) {
        return adj.getOrDefault(node, List.of());
    }

    public int size() { return adj.size(); }
}
