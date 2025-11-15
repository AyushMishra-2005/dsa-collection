/* Cycle detection in undirected graphs */

package GRAPHS_CONCEPTS;
import java.util.*;
public class CycleDetectionUndirected {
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

    public static boolean findDfs(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        for(int i = 0; i<graph.length; i++){
            if(visited[i] == false){
                if(helper(graph, visited, i, -1)){
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean helper(ArrayList<edge>[] graph, boolean[] visited, int curr, int par){
        visited[curr] = true;
        for(int i = 0; i<graph.length; i++){
            edge temp = graph[curr].get(i);
            if(visited[temp.dest] == true && temp.dest != par){
                return true;
            }
            else if(visited[temp.dest] == false){
                if(helper(graph, visited, temp.dest, curr) == true){
                    return true;
                }
            }
        }

        return false;
    }
    public static void main(String[] args) {
        int v = 7;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        for(int i = 0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }

        //0 - vertex
        graph[0].add(new edge(0, 1, 1));
        graph[0].add(new edge(0, 2, 1));

        //1 - vertex
        graph[1].add(new edge(1,0,1));
        graph[1].add(new edge(1,3,1));

        //2 - vertex
        graph[2].add(new edge(2, 0, 1));
        graph[2].add(new edge(2, 4, 1));

        //3 - vertex
        graph[3].add(new edge(3, 1, 1));
        graph[3].add(new edge(3, 4, 1));
        graph[3].add(new edge(3, 5, 1));

        //4 - vertex
        graph[4].add(new edge(4, 2, 1));
        graph[4].add(new edge(4, 3, 1));
        graph[4].add(new edge(4, 5, 1));

        //5 - vertex
        graph[5].add(new edge(5, 3, 1));
        graph[5].add(new edge(5, 4, 1));
        graph[5].add(new edge(5, 6, 1));

        //6 - vertex
        graph[6].add(new edge(6, 5, 1));

        System.out.println(findDfs(graph));
    }
}

































