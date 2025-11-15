package Practice;

import java.util.*;
//Prims algorithm

class Node implements Comparable<Node> {
  int parent;
  int dest;
  int wt;

  Node(int parent, int dest, int wt) {
    this.parent = parent;
    this.dest = dest;
    this.wt = wt;
  }

  public int compareTo(Node e) {
    return this.wt - e.wt;
  }
}

public class Practice2 {
  List<List<Node>> adj;
  int v;

  public Practice2(int v) {
    this.v = v;
    adj = new ArrayList<>();
    for (int i = 0; i < v; i++) {
      adj.add(new ArrayList<>());
    }
  }

  public void addNode(int u, int v, int w) {
    adj.get(u).add(new Node(u, v, w));
    adj.get(v).add(new Node(v, u, w));
  }

  public void prims(int st) {
    boolean[] visited = new boolean[v];
    List<Node> mst = new ArrayList<>();
    PriorityQueue<Node> pq = new PriorityQueue<>();
    pq.add(new Node(-1, 0, 0));

    while (!pq.isEmpty()) {
      Node curr = pq.poll();
      int dest = curr.dest;

      if (visited[dest])
        continue;
      visited[dest] = true;
      if (curr.parent != -1) {
        mst.add(curr);
      }

      for (Node Node : adj.get(dest)) {
        int neigh = Node.dest;
        if (!visited[neigh]) {
          pq.add(new Node(dest, neigh, Node.wt));
        }
      }

    }

    int totalWeight = 0;
    System.out.println("Nodes in the Minimum Spanning Tree:");
    for (Node e : mst) {
      System.out.println(e.parent + " - " + e.dest + " : " + e.wt);
      totalWeight += e.wt;
    }
    System.out.println("Total weight of MST = " + totalWeight);
  }

  public static void main(String[] args) {
    Practice2 g = new Practice2(5);

    g.addNode(0, 1, 2);
    g.addNode(0, 3, 6);
    g.addNode(1, 2, 3);
    g.addNode(1, 3, 8);
    g.addNode(1, 4, 5);
    g.addNode(2, 4, 7);
    g.addNode(3, 4, 9);

    g.prims(0);
  }
}
