package PrimsAlgorithm;

import java.util.*;

public class PrimsAlogrithm {
  static class Node implements Comparable<Node> {
    int parent;
    int dest;
    int weight;

    Node(int parent, int dest, int weight) {
      this.parent = parent;
      this.dest = dest;
      this.weight = weight;
    }

    public int compareTo(Node other) {
      return this.weight - other.weight;
    }
  }

  public static void primsMST(int[][] graph) {
    int n = graph.length;
    boolean[] visited = new boolean[n];
    List<Node> mst = new ArrayList<>();

    PriorityQueue<Node> pq = new PriorityQueue<>();
    pq.add(new Node(-1, 0, 0));

    while (!pq.isEmpty()) {
      Node current = pq.poll();
      int u = current.dest;
      if (visited[u]){
        continue;
      }
      
      visited[u] = true;

      if (current.parent != -1) {
        mst.add(current);
      }

      for (int v = 0; v < n; v++) {
        int weight = graph[u][v];
        if (weight != 0 && !visited[v]) {
          pq.add(new Node(u, v, weight));
        }
      }
    }

    int totalWeight = 0;
    for (Node node : mst) {
      System.out.println(node.parent + " --> " + node.dest + "\t" + node.weight);
      totalWeight += node.weight;
    }
    System.out.println("Total weight : " + totalWeight);

  }

  public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // int n = sc.nextInt();
    // int[][] graph = new int[n][n];
    // for(int i = 0; i<n; i++){
    // for(int j = 0; j<n; j++){
    // graph[i][j] = sc.nextInt();
    // }
    // }

    int[][] graph = {
      { 0, 2, 6, 5 },
      { 2, 0, 0, 8 },
      { 6, 0, 0, 0 },
      { 5, 8, 0, 0 }
    };

    primsMST(graph);

    // sc.close();
  }
}
