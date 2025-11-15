package Practice;
import java.util.*;

public class Practice11 {
  List<List<Integer>> adj;
  List<List<Integer>> revAdj;
  int v;
  boolean[] visited;
  Stack<Integer> st;

  public Practice11(int v){
    adj = new ArrayList<>();
    revAdj = new ArrayList<>();
    for(int i = 0; i<v; i++){
      adj.add(new ArrayList<>());
      revAdj.add(new ArrayList<>());
    }
    visited = new boolean[v];
    st = new Stack<>();
    this.v = v;
  }

  public void addEdge(int u, int v){
    adj.get(u).add(v);
    revAdj.get(v).add(u);
  }

  public void dfs1(int node){
    if(visited[node]) return;
    visited[node] = true;

    for(int i = 0; i<adj.get(node).size(); i++){
      int neigh = adj.get(node).get(i);
      if(!visited[neigh]){
        dfs1(neigh);
      }
    }

    st.push(node);
  }

  public void dfs2(int node){
    if(visited[node]) return;
    visited[node] = true;

    System.out.print(node+ " ");

    for(int i = 0; i<revAdj.get(node).size(); i++){
      int neigh = revAdj.get(node).get(i);
      if(!visited[neigh]){
        dfs2(neigh);
      }
    }
  }

  public void kosaraju(){
    for(int i = 0; i<v; i++){
      if(!visited[i]) dfs1(i);
    }

    Arrays.fill(visited, false);

    while(!st.isEmpty()){
      int curr = st.pop();
      if(visited[curr]) continue;

      dfs2(curr);
      System.out.println();
    }

  }

  public static void main(String[] args) {
    Practice11 ka = new Practice11(8);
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
