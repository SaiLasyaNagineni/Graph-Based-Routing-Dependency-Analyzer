package com.lasya.graph.model;

public record Edge<T>(T to, int weight) {
    public Edge(T to) { this(to, 1); }
}
