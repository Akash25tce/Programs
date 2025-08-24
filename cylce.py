import sys
def dfs(start_node, graph, visited):
    stack = [start_node]
    visited.add(start_node)
    nodes, edges = 0, 0 
    
    while stack:
        curr = stack.pop()
        nodes += 1
        for neighbor in graph[curr]:
            edges += 1
            if neighbor not in visited:
                visited.add(neighbor)
                stack.append(neighbor)
    
    return nodes, edges // 2

def main():
    n, m = map(int, input().strip().split())
    graph = {i: [] for i in range(1, n + 1)}

    for _ in range(m):
        u, v = map(int, input().strip().split())
        graph[u].append(v)
        graph[v].append(u)

    visited = set()
    edges_to_remove = 0

    for node in range(1, n + 1):
        if node not in visited:
            nodes, edges = dfs(node, graph, visited)
            edges_to_remove += edges - (nodes - 1)

    print(edges_to_remove)

if name == "main":
    main()



    //java
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // Number of nodes
        int m = sc.nextInt(); // Number of edges

        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            graph.put(i, new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        
        Set<Integer> visited = new HashSet<>();
        int edgesToRemove = 0;

        for (int node = 1; node <= n; node++) {
            if (!visited.contains(node)) {
                int[] result = dfs(node, graph, visited);
                int nodes = result[0];
                int edges = result[1];
                edgesToRemove += edges - (nodes - 1);
            }
        }

        System.out.println(edgesToRemove);
        sc.close();
    }

    private static int[] dfs(int startNode, Map<Integer, List<Integer>> graph, Set<Integer> visited) {
        Stack<Integer> stack = new Stack<>();
        stack.push(startNode);
        visited.add(startNode);
        
        int nodes = 0, edges = 0;
        
        while (!stack.isEmpty()) {
            int curr = stack.pop();
            nodes++;
            for (int neighbor : graph.get(curr)) {
                edges++;
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    stack.push(neighbor);
                }
            }
        }
        
        return new int[]{nodes, edges / 2};
    }
}
