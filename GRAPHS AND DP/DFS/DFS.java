package DFS;
import java.util.*;

public class DFS {
  private List<List<Integer>> adj;
  private boolean visited[];

  public DFS(int v) {
    adj = new ArrayList<>();
    visited = new boolean[v];
    for (int i = 0; i < v; i++) {
      adj.add(new ArrayList<>());
    }
  }

  public void addEdge(int u, int v) {
    adj.get(u).add(v);
    adj.get(v).add(u);
  }

  public void dfs(int node) {
    if (visited[node])
      return;

    visited[node] = true;
    System.out.print(node+" ");

    for (int i = 0; i < adj.get(node).size(); i++) {
      int neigh = adj.get(node).get(i);
      if (!visited[neigh]) {
        dfs(neigh);
      }
    }

  }

  public static void main(String[] args) {
    DFS g = new DFS(10);
    g.addEdge(1, 2);
    g.addEdge(1, 6);
    g.addEdge(2, 3);
    g.addEdge(2, 4);
    g.addEdge(6, 7);
    g.addEdge(6, 9);
    g.addEdge(4, 5);
    g.addEdge(7, 8);
    g.addEdge(5, 8);

    g.dfs(1);

  }
}
