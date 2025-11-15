/* Code for dfs if many graphs are present in one graph without connections */

package GRAPHS_CONCEPTS;
import java.util.ArrayList;
public class ConnectedComponect_DFS {
    static class edge{
        int src;
        int dest;
        int wt;

        public edge(int src, int dest, int wt){
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }   
    }

    public static void getDfs(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        for(int i = 0; i<graph.length; i++){
            if(visited[i] == false){
                getDfsUtil(graph, visited, i);
            }
        }
    }
    private static void getDfsUtil(ArrayList<edge>[] graph, boolean[] visited, int curr){
        System.out.println(curr);
        visited[curr] = true;

        for(int i = 0; i<graph[curr].size(); i++){
            edge temp = graph[curr].get(i);
            if(visited[temp.dest] == false ){
                getDfsUtil(graph, visited, temp.dest);
            }
        }
    }
    public static void main(String[] args) {
        
    }
}












































