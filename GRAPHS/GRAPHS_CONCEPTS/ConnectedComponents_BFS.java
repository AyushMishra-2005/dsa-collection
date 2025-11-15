/* Code for bfs if many graphs are present in one graph without connections */

package GRAPHS_CONCEPTS;
import java.util.*;

public class ConnectedComponents_BFS {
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
    public static void bfs(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        for(int i = 0; i<graph.length; i++){
            if(visited[i] == false){
                bfsUtil(graph, visited);
            }
        }
    }
    private static void bfsUtil(ArrayList<edge>[] graph, boolean[] visited){
        Queue<Integer> qu = new LinkedList<>();
        qu.add(0);
        while(qu.size() != 0){
            int curr = qu.remove();
            if(visited[curr] == false){
                ArrayList<edge> temp = graph[curr];
                for(int i = 0; i<temp.size(); i++){
                    qu.add(temp.get(i).dest);
                }
                System.out.println(temp.get(0).src);
                visited[curr] = true;
            }


        }
    }
    public static void main(String[] args) {
        
    }
}
















































