package KosarajusAlgorithm;

import java.util.*;

public class KosarajusAlgorithm {
  private List<List<Integer>> adj;
  private int v;
  private boolean[] visited;
  private static Stack<Integer> st;
  private List<List<Integer>> reversedAdj;

  public KosarajusAlgorithm(int v) {
    this.v = v;
    adj = new ArrayList<>();
    visited = new boolean[v];
    st = new Stack<>();
    reversedAdj = new ArrayList<>();
    for (int i = 0; i < v; i++) {
      adj.add(new ArrayList<>());
      reversedAdj.add(new ArrayList<>());
    }
  }

  public void addEdge(int u, int v) {
    adj.get(u).add(v);
    reversedAdj.get(v).add(u);
  }

  public void dfs1(int node){
    if(visited[node]) return;
    visited[node] = true;

    for(int neigh : adj.get(node)){
      if(!visited[neigh]) dfs1(neigh);
    }

    st.push(node);
  }

  public void dfs2(int node){
    if(visited[node]) return;
    visited[node] = true;

    System.out.print(node+" ");
    
    for(int neigh : reversedAdj.get(node)){
      if(!visited[neigh]) dfs2(neigh);
    } 
  }

  public void kosaraju() {
    for (int i = 0; i < v; i++) {
      if (!visited[i]) dfs1(i);
    }

    Arrays.fill(visited, false);

    while (!st.isEmpty()) {
      int curr = st.pop();
      if (visited[curr]) continue;

      dfs2(curr);
      System.out.println();
    }
  }

  public static void main(String[] args) {
    KosarajusAlgorithm ka = new KosarajusAlgorithm(8);
    ka.addEdge(0, 1);
    ka.addEdge(1, 2);
    ka.addEdge(2, 0);
    ka.addEdge(2, 3);
    ka.addEdge(3, 4);
    ka.addEdge(4, 5);
    ka.addEdge(4, 7);
    ka.addEdge(5, 6);
    ka.addEdge(6, 7);
    ka.addEdge(6, 4);

    ka.kosaraju();
  }
}
