package BFS;
import java.util.*;

public class BFS {
  private int v;
  private List<List<Integer>> adj;

  public BFS(int v){
    this.v = v;
    adj = new ArrayList<>();
    for(int i = 0; i<v; i++){
      adj.add(new ArrayList<>());
    }
  }

  public void addEdge(int u, int v){
    adj.get(u).add(v);
    adj.get(v).add(u);
  }

  public void bfs(int start){
    Queue<Integer> qu = new LinkedList<>();
    boolean[] visited = new boolean[v];

    qu.add(start);

    while(!qu.isEmpty()){
      int curr = qu.poll();
      if(visited[curr]) continue;

      System.out.print(curr+" ");
      visited[curr] = true;

      for(int i = 0; i<adj.get(curr).size(); i++){
        int neigh = adj.get(curr).get(i);
        if(!visited[neigh]){
          qu.add(neigh);
        }
      }
    }

  }
  public static void main(String[] args){
    BFS g = new BFS(10);
    g.addEdge(1, 2);
    g.addEdge(1, 6);
    g.addEdge(2, 3);
    g.addEdge(2, 4);
    g.addEdge(6, 7);
    g.addEdge(6, 9);
    g.addEdge(4, 5);
    g.addEdge(7, 8);
    g.addEdge(5, 8);

    g.bfs(1);


  }
}
