/* Find the bridge in the graph usint Targens algorithm */

package GRAPHS_CONCEPTS;
import java.util.*;
public class BridgeInA_Graph {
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

    public static void BridgeInAGraph(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        int[] dist = new int[graph.length];
        int[] low = new int[graph.length];
        for(int i = 0; i<graph.length; i++){
            if(visited[i] == false){
                dfs(graph, visited, dist, low, i, -1);
            }
        }
    }
    static int time = 0;
    private static void dfs(ArrayList<edge>[] graph, boolean[] visited, int[] dist, int[] low, int curr, int parent){
        visited[curr] = true;
        ++time;
        dist[curr] = time;
        low[curr] = time;

        for(int i = 0; i<graph[curr].size(); i++){
            edge temp = graph[curr].get(i);
            if(parent == temp.dest){
                continue;
            }
            else if(visited[temp.dest] == false){

                dfs(graph, visited, dist, low, temp.dest, temp.src);

                low[curr] = Math.min(low[curr], low[temp.dest]);

                if(dist[curr] < low[temp.dest]){
                    System.out.println("Bridge is found from node "+ curr + " to node "+ temp.dest);
                }

            }else if(visited[temp.dest] == true){
                low[curr] = Math.min(low[curr], dist[temp.dest]);
            }
        }


    }
    public static void main(String[] args) {
        int v = 6;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        for(int i = 0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }

        // vertex - 0
        graph[0].add(new edge(0, 1, 0));
        graph[0].add(new edge(0, 2, 0));
        graph[0].add(new edge(0, 3, 0));

        // vertex - 1
        graph[1].add(new edge(1, 0, 0));
        graph[1].add(new edge(1, 2, 0));

        // vertex - 2
        graph[2].add(new edge(2, 1, 0));
        graph[2].add(new edge(2, 0, 0));

        // vertex - 3
        graph[3].add(new edge(3, 0, 0));
        graph[3].add(new edge(3, 4, 0));
        graph[3].add(new edge(3, 5, 0));

        // vertex - 4
        graph[4].add(new edge(4, 3, 0));
        graph[4].add(new edge(4, 5, 0));

        // vertex - 5
        graph[5].add(new edge(5, 3, 0));
        graph[5].add(new edge(5, 4, 0));
        
        BridgeInAGraph(graph);
    }
}
















































