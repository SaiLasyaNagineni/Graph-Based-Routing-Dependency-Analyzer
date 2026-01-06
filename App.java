package com.lasya.graph;

import com.lasya.graph.analysis.DependencyAnalyzer;
import com.lasya.graph.algorithms.BFS;
import com.lasya.graph.algorithms.ShortestPath;
import com.lasya.graph.model.Graph;

public class App {
    public static void main(String[] args) {
        Graph<String> g = new Graph<>(true);

        // A depends on B and C => edges B->A, C->A (prereq -> dependent)
        g.addEdge("B", "A");
        g.addEdge("C", "A");
        g.addEdge("D", "B");

        System.out.println("Reachable from D: " + BFS.reachable(g, "D"));
        System.out.println("Execution order: " + DependencyAnalyzer.computeExecutionOrder(g));

        System.out.println("Shortest path D->A: " + ShortestPath.shortestPathUnweighted(g, "D", "A"));
    }
}
