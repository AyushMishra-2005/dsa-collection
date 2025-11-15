package Practice;

import java.util.*;

class Edge {
  int dest;
  int wt;

  public Edge(int dest, int wt) {
    this.dest = dest;
    this.wt = wt;
  }

  public int compareTo(Edge edge) {
    return this.wt - edge.wt;
  }
}

public class Practice13 {
  List<List<Edge>> adj;
  List<Integer> rank;
  List<Integer> parents;
  int v;

  public Practice13(int v) {
    adj = new ArrayList<>();
    rank = new ArrayList<>();
    parents = new ArrayList<>();
    for (int i = 0; i < v; i++) {
      adj.add(new ArrayList<>());
      rank.add(0);
      parents.add(i);
    }
    this.v = v;
  }

  public int findParent(int node) {
    if (node == parents.get(node))
      return node;

    parents.set(node, findParent(parents.get(node)));

    return parents.get(node);
  }

  public void unionByRank(int u, int v) {
    int pu = findParent(u);
    int pv = findParent(v);
    if (pu == pv) {
      return;
    }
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

  public void addEdge(int src, int dest, int wt) {
    adj.get(src).add(new Edge(dest, wt));
    adj.get(dest).add(new Edge(src, wt)); 
  }

  public static void main(String[] args) {

  }
}
