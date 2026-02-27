package main.java.dev.wntr.graphlib.core;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

public class Node {
    private String id;
    private Map<String, Object> states;
    private List<Edge> edges;

    public Node(String id) {
        this.id = id;
        this.states = new HashMap<>();
        this.edges = new ArrayList<>();
    }

    public List<Edge> getEdges() {
        return edges;
    }
    public void addEdge(Edge edge) {
        this.edges.add(edge);
    }

}
