package main.java.dev.wntr.graphlib.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {
	
    // adjacency list representation of the graph
    private Map<String, Node> nodes;
    private Map<String, Edge> edges;

    // initialize creates an empty graph
    public Graph() {
        this.nodes = new HashMap<>();
        this.edges = new HashMap<>();
    }

    public Boolean addNode(String id) {
        if (!nodes.containsKey(id)) {
            nodes.put(id, new Node(id));
            return true;
        }
        return false;
    }

    public Boolean addEdge(String id, String node1Id, String node2Id, double weight, Boolean directed) {
        if (!edges.containsKey(id) && nodes.containsKey(node1Id) && nodes.containsKey(node2Id)) {
            Edge edge = new Edge(id, node1Id, node2Id, weight, directed);
            edges.put(id, edge);
            nodes.get(node1Id).addEdge(edge);
            if (!directed) {
                nodes.get(node2Id).addEdge(edge);
            }
            return true;
        }
        return false;
    }

    public List<Edge> getNeighbours(String nodeId) {
        if (nodes.containsKey(nodeId)) {
            return nodes.get(nodeId).getEdges();
        }
        return null;
    }


    public boolean removeNode(String id) {
        Node node = nodes.get(id);
        if (node == null) return false;

        for (Edge edge : new ArrayList<>(node.getEdges())) {
            removeEdge(edge.getId());
        }

        nodes.remove(id);
        return true;
    }

    public boolean removeEdge(String id) {
        Edge edge = edges.get(id);
        if (edge == null) return false;

        edge.getSource().getEdges().remove(edge);
        edge.getTarget().getEdges().remove(edge);

        edges.remove(id);
        return true;
    }
}
