package main.java.dev.wntr.graphlib.core;

import java.util.ArrayList;

public class Edge {
    private String id;
    private Node source;
    private Node target;
    // weight, defaults to 1.0
    private double weight;
    private Boolean directed;

    public Edge(String id, String node1Id, String node2Id, double weight, Boolean directed) {
        this.id = id;
        this.source = new Node(node1Id);
        this.target = new Node(node2Id);
        this.weight = weight;
        this.directed = directed;
    }
}
