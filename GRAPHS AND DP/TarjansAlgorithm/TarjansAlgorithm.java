package TarjansAlgorithm;
import java.util.*;

public class TarjansAlgorithm{
  private List<List<Integer>> adj;
  private int v;
  private boolean[] visited;
  private int[] time;
  private int[] low;
  private int timer;

  public TarjansAlgorithm(int v){
    this.v = v;
    visited = new boolean[v];
    time = new int[v];
    low = new int[v];
    adj = new ArrayList<>();
    for(int i = 0; i<v; i++){
      adj.add(new ArrayList<>());
    }
  }

  public void addEdge(int u, int v){
    adj.get(u).add(v);
    adj.get(v).add(u);
  }

  public void tarjans_dfs(int node, int parent){
    if(visited[node]){
      return;
    }

    visited[node] = true;
    low[node] = time[node] = timer++;

    for(int i = 0; i<adj.get(node).size(); i++){
      int neigh = adj.get(node).get(i);
      if(neigh == parent) continue;

      if(!visited[neigh]){
        tarjans_dfs(neigh, node);
        low[node] = Math.min(low[node], low[neigh]);
        if(low[neigh] > time[node]){
          System.out.println("Bridge: "+ node + " - "+neigh);
        }
      }else{
        low[node] = Math.min(low[node], time[neigh]);
      }
    }
  }

  public void findBridge(){
    for(int i = 0; i<v; i++){
      if(!visited[i]){
        tarjans_dfs(i, -1);
      }
    }
  }

  public static void main(String[] args) {
    TarjansAlgorithm ta = new TarjansAlgorithm(13);
    ta.addEdge(1, 2);
    ta.addEdge(1, 4);
    ta.addEdge(2, 3);
    ta.addEdge(4, 3);
    ta.addEdge(4, 5);
    ta.addEdge(5, 6);
    ta.addEdge(6, 7);
    ta.addEdge(6, 9);
    ta.addEdge(7, 8);
    ta.addEdge(9, 8);
    ta.addEdge(8, 10);
    ta.addEdge(10, 11);
    ta.addEdge(10, 12);
    ta.addEdge(11, 12);

    ta.findBridge();
  }
}