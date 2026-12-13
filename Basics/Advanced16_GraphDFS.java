import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Advanced16_GraphDFS {
    static List<Integer> depthFirstSearch(List<List<Integer>> graph, int start) {
        boolean[] visited = new boolean[graph.size()];
        List<Integer> order = new ArrayList<>();
        visit(graph, start, visited, order);
        return order;
    }

    private static void visit(List<List<Integer>> graph, int node, boolean[] visited, List<Integer> order) {
        visited[node] = true;
        order.add(node);
        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) visit(graph, neighbor, visited, order);
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int index = 0; index < 5; index++) graph.add(new ArrayList<>());
        graph.get(0).addAll(Arrays.asList(1, 2));
        graph.get(1).addAll(Arrays.asList(0, 3));
        graph.get(2).addAll(Arrays.asList(0, 4));
        graph.get(3).add(1);
        graph.get(4).add(2);
        System.out.println(depthFirstSearch(graph, 0));
    }
}