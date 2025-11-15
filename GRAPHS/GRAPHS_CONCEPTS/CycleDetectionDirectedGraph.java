package GRAPHS_CONCEPTS;
import java.util.*;

public class CycleDetectionDirectedGraph {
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

    public static void detectCycle(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        boolean[] stack = new boolean[graph.length];
        for(int i = 0; i<graph.length; i++){
            if(visited[i] == false){
                if(helper(graph, visited, stack, i)){
                    System.out.println(true);
                    return;
                }
            }
        }
        System.out.println(false);
    }
    
    private static boolean helper(ArrayList<edge>[] graph, boolean[] visited, boolean[] stack, int curr){
        visited[curr] = true;
        stack[curr] = true;
        for(int i = 0; i<graph[curr].size(); i++){
            edge temp = graph[curr].get(i);
            if(stack[temp.dest] == true){
                return true;
            }
            else if(visited[temp.dest] == false){
                if(helper(graph, visited, stack, temp.dest) == true){
                    return true;
                }
            }
        }
        stack[curr] = false;
        return false;
    }

    public static void main(String[] args) {
        int v = 4;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        for(int i= 0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }

        // 0 - vertex
        graph[0].add(new edge(0, 2, 1));

        // 1 - vertex
        graph[1].add(new edge(1, 0, 1));

        // 2 - vertex
        graph[2].add(new edge(2, 3, 1));

        // 3 - vertex
        graph[3].add(new edge(3,0,1));


        detectCycle(graph);
    }
}













































