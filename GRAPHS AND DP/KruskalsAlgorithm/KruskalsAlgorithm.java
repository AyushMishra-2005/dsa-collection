package KruskalsAlgorithm;

import java.util.*;

class Edge implements Comparable<Edge> {
  int src, dest, weight;

  public Edge(int src, int dest, int weight) {
    this.src = src;
    this.dest = dest;
    this.weight = weight;
  }

  public int compareTo(Edge compareEdge) {
    return this.weight - compareEdge.weight;
  }
}

class DisjointSet {
  List<Integer> rank = new ArrayList<>();
  List<Integer> parents = new ArrayList<>();

  public DisjointSet(int n) {
    for (int i = 0; i <= n; i++) {
      rank.add(0);
      parents.add(i);
    }
  }

  public int findUPar(int node) {
    if (node == parents.get(node)) {
      return node;
    }

    parents.set(node, findUPar(parents.get(node)));

    return parents.get(node);
  }

  public void unionByRank(int u, int v) {
    int pu = findUPar(u);
    int pv = findUPar(v);

    if (pu == pv)
      return;

    int ru = rank.get(pu);
    int rv = rank.get(pv);

    if (ru < rv) {
      parents.set(pu, pv);
    } else if (ru > rv) {
      parents.set(pv, pu);
    } else {
      rank.set(pu, ru + 1);
      parents.set(pv, pu);
    }
  }

}

public class KruskalsAlgorithm {
  public static void main(String[] args) {
    int n = 7;
    List<List<int[]>> adj = new ArrayList<>();
    for (int i = 0; i < n; i++)
      adj.add(new ArrayList<>());

    adj.get(5).add(new int[] { 4, 9 });
    adj.get(4).add(new int[] { 5, 9 });

    adj.get(4).add(new int[] { 1, 1 });
    adj.get(1).add(new int[] { 4, 1 });

    adj.get(4).add(new int[] { 3, 5 });
    adj.get(3).add(new int[] { 4, 5 });

    adj.get(1).add(new int[] { 2, 2 });
    adj.get(2).add(new int[] { 1, 2 });

    adj.get(1).add(new int[] { 3, 3 });
    adj.get(3).add(new int[] { 1, 3 });

    adj.get(3).add(new int[] { 6, 8 });
    adj.get(6).add(new int[] { 3, 8 });

    adj.get(2).add(new int[] { 6, 7 });
    adj.get(6).add(new int[] { 2, 7 });

    List<Edge> edges = new ArrayList<>();
    for (int i = 0; i < adj.size(); i++) {
      for (int j = 0; j < adj.get(i).size(); j++) {
        int u = i;
        int v = adj.get(i).get(j)[0];
        int w = adj.get(i).get(j)[1];
        if (u < v)
          edges.add(new Edge(u, v, w));
      }
    }

    Collections.sort(edges);
    int mstWt = 0;
    List<Edge> mst = new ArrayList<>();

    DisjointSet ds = new DisjointSet(n+1);

    for (int i = 0; i < edges.size(); i++) {
      int src = edges.get(i).src;
      int dest = edges.get(i).dest;
      int weight = edges.get(i).weight;

      if (ds.findUPar(src) != ds.findUPar(dest)) {
        mstWt += weight;
        mst.add(new Edge(src, dest, weight));
        ds.unionByRank(src, dest);
      }

    }

    System.out.println("Weight of the MST is: " + mstWt);
    for (int i = 0; i < mst.size(); i++) {
      System.out.println("{ " + mst.get(i).src + " - " + mst.get(i).dest + " }");
    }

  }
}
