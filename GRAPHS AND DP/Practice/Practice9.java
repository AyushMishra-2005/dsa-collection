package Practice;

// Floyd Warshall algorith
import java.util.*;

class Nodee {
  int dest;
  int wt;

  Nodee(int dest, int wt) {
    this.dest = dest;
    this.wt = wt;
  }
}

public class Practice9 {
  private List<List<Nodee>> adj;
  private int v;

  public Practice9(int v) {
    this.v = v;
    adj = new ArrayList<>();
    for (int i = 0; i < v; i++) {
      adj.add(new ArrayList<>());
    }
  }

  public void addEdge(int u, int v, int w) {
    adj.get(u).add(new Nodee(v, w));
  }

  public void floydWarshall() {
    int[][] dp = new int[v][v];
    for (int i = 0; i < v; i++) {
      Arrays.fill(dp[i], Integer.MAX_VALUE);
    }

    for(int i = 0; i<v; i++){
      dp[i][i] = 0;
    }

    for (int i = 0; i < v; i++) {
      List<Nodee> Nodee = adj.get(i);
      for (Nodee temp : Nodee) {
        dp[i][temp.dest] = temp.wt;
      }
    }

    for (int Nodee = 0; Nodee < v; Nodee++) {
      for (int i = 0; i < v; i++) {
        for (int j = 0; j < v; j++) {
          if (dp[i][Nodee] != Integer.MAX_VALUE && dp[Nodee][j] != Integer.MAX_VALUE) {
            dp[i][j] = Math.min(dp[i][j], dp[i][Nodee] + dp[Nodee][j]);
          }
        }
      }
    }

    for (int i = 0; i < v; i++) {
      for (int j = 0; j < v; j++) {
        System.out.print(dp[i][j] == Integer.MAX_VALUE ? "INF " : dp[i][j] + " ");
      }
      System.out.println();
    }

  }

  public static void main(String[] args) {
    Practice9 fw = new Practice9(4);
    fw.addEdge(0, 1, 2);
    fw.addEdge(1, 0, 1);
    fw.addEdge(3, 0, 3);
    fw.addEdge(3, 1, 5);
    fw.addEdge(3, 2, 4);
    fw.addEdge(1, 2, 3);

    fw.floydWarshall();
  }
}
