package Practice;
import java.util.*;

class Edge implements Comparable<Edge>{
  int node;
  int weight;
  public Edge(int node, int weight){
    this.node = node;
    this.weight = weight;
  }

  public int compareTo(Edge e){
    return this.weight - e.weight;
  }
}
public class practice1 {
  List<List<Edge>> adj;
  int v;

  public practice1(int v){
    adj = new ArrayList<>();
    this.v = v;
    for(int i = 0; i<=v; i++){
      adj.add(new ArrayList<>());
    }
  }

  public void addEdge(int u, int v, int w){
    adj.get(u).add(new Edge(v, w));
    adj.get(v).add(new Edge(u, w));
  }

  public void dijkstrasAlgo(int start){
    int[] dist = new int[v+1];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[start] = 0;

    boolean[] visited = new boolean[v+1];
    PriorityQueue<Edge> pq = new PriorityQueue<>();
    pq.add(new Edge(start, 0));

    while(!pq.isEmpty()){
      Edge curr = pq.poll();
      int node = curr.node;
      if(visited[node]) continue;

      visited[node] = true;

      for(int i = 0; i<adj.get(node).size(); i++){
        Edge neighbor = adj.get(node).get(i);
        int newDist = dist[node] + neighbor.weight;
        if(newDist < dist[neighbor.node]){
          dist[neighbor.node] = v;
          pq.offer(new Edge(neighbor.node, newDist));
        }
      }

    }

  }

  public static void main(String[] args){
    // Scanner sc = new Scanner(System.in);
  }
}
















