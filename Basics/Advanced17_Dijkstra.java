import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Advanced17_Dijkstra {
    static class Edge {
        int destination;
        int weight;

        Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    static class State implements Comparable<State> {
        int node;
        long distance;

        State(int node, long distance) {
            this.node = node;
            this.distance = distance;
        }

        public int compareTo(State other) {
            return Long.compare(distance, other.distance);
        }
    }

    static long[] shortestPaths(List<List<Edge>> graph, int start) {
        long[] distances = new long[graph.size()];
        Arrays.fill(distances, Long.MAX_VALUE);
        distances[start] = 0;
        PriorityQueue<State> queue = new PriorityQueue<>();
        queue.add(new State(start, 0));
        while (!queue.isEmpty()) {
            State current = queue.remove();
            if (current.distance != distances[current.node]) continue;
            for (Edge edge : graph.get(current.node)) {
                if (edge.weight < 0) throw new IllegalArgumentException("Weights must be non-negative");
                long candidate = current.distance + edge.weight;
                if (candidate < distances[edge.destination]) {
                    distances[edge.destination] = candidate;
                    queue.add(new State(edge.destination, candidate));
                }
            }
        }
        return distances;
    }

    public static void main(String[] args) {
        List<List<Edge>> graph = new ArrayList<>();
        for (int index = 0; index < 5; index++) graph.add(new ArrayList<>());
        graph.get(0).add(new Edge(1, 4));
        graph.get(0).add(new Edge(2, 1));
        graph.get(2).add(new Edge(1, 2));
        graph.get(1).add(new Edge(3, 1));
        graph.get(2).add(new Edge(3, 5));
        graph.get(3).add(new Edge(4, 3));
        System.out.println(Arrays.toString(shortestPaths(graph, 0)));
    }
}