package FloydWarshall;
import java.util.*;
class Edge{
  int v, w;
  public Edge(int v, int w){
    this.v = v;
    this.w = w;
  }
}

public class FloydWarshall {
  private List<List<Edge>> adj;
  private int v;
  private int[][] dp;

  public FloydWarshall(int v){
    adj = new ArrayList<>();
    dp = new int[v][v];
    this.v = v;
    for(int i = 0; i<v; i++){
      adj.add(new ArrayList<>());
    }
  }

  public void addEdge(int u, int v, int w){
    adj.get(u).add(new Edge(v, w));
  }

  public void floydWarshall(){
    for(int i = 0; i<v; i++){
      Arrays.fill(dp[i], Integer.MAX_VALUE);
      dp[i][i] = 0;
    }

    for(int i = 0; i<v; i++){
      List<Edge> temp = adj.get(i);
      for(Edge e : temp){
        dp[i][e.v] = e.w;
      }
    }

    for(int node = 0; node < v; node++){
      for(int i = 0; i<v; i++){
        for(int j = 0; j<v; j++){
          if(dp[i][node] != Integer.MAX_VALUE && dp[node][j] != Integer.MAX_VALUE){
            dp[i][j] = Math.min(dp[i][j], dp[i][node]+dp[node][j]);
          }
        }
      }
    }

    for(int i = 0; i<v; i++){
      for(int j = 0; j<v; j++){
        System.out.print(dp[i][j] == Integer.MAX_VALUE ? "INF " : dp[i][j] + " ");
      }
      System.out.println();
    }
  }

  public static void main(String[] args) {
    FloydWarshall fw = new FloydWarshall(4);
    fw.addEdge(0, 1, 2);
    fw.addEdge(1, 0, 1);
    fw.addEdge(3, 0, 3);
    fw.addEdge(3, 1, 5);
    fw.addEdge(3, 2, 4);
    fw.addEdge(1, 2, 3);

    fw.floydWarshall();

  }
}
