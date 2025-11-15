package Practice;

import java.util.*;
// dijkstras

class Nodeee implements Comparable<Nodeee> {
  int dest;
  int wt;

  public Nodeee(int dest, int wt) {
    this.dest = dest;
    this.wt = wt;
  }

  public int compareTo(Nodeee Nodeee) {
    return this.wt - Nodeee.wt;
  }
}

public class Practice12 {
  List<List<Nodeee>> adj;
  int v;

  public Practice12(int v) {
    this.v = v;
    adj = new ArrayList<>();
    for (int i = 0; i < v; i++) {
      adj.add(new ArrayList<>());
    }
  }

  public void addEdge(int u, int v, int w) {
    adj.get(u).add(new Nodeee(v, w));
    adj.get(v).add(new Nodeee(u, w));
  }

  public void dijkstras(int start) {
    boolean[] visited = new boolean[v];
    int[] dist = new int[v];

    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[start] = 0;

    PriorityQueue<Nodeee> pq = new PriorityQueue<>();
    pq.add(new Nodeee(start, 0));

    while (!pq.isEmpty()) {
      Nodeee currNodeee = pq.poll();
      int curr = currNodeee.dest;

      if (visited[curr])
        continue;

      visited[curr] = true;

      for (int i = 0; i < adj.get(curr).size(); i++) {
        Nodeee neighNodeee = adj.get(curr).get(i);
        int neigh = neighNodeee.dest;
        int w = neighNodeee.wt;
        if (!visited[neigh] && dist[curr] + w < dist[neigh]) {
          int cost = dist[curr] + w;
          dist[neigh] = cost;
          pq.add(new Nodeee(neigh, cost));
        }
      }

    }

    System.out.println("Shortest distance from Nodeee " + start + ":");
    for (int i = 0; i < v; i++) {
      System.out.println(start + " -> " + i + " = " + dist[i]);
    }

  }

  public static void main(String[] args) {
    Practice12 graph = new Practice12(6);

    graph.addEdge(0, 1, 4);
    graph.addEdge(0, 2, 1);
    graph.addEdge(2, 1, 2);
    graph.addEdge(1, 3, 1);
    graph.addEdge(2, 3, 5);
    graph.addEdge(3, 4, 3);
    graph.addEdge(1, 5, 10);

    graph.dijkstras(0);
  }
}
