/* Topological sorting on directed acyclic graph(DAG) */

package GRAPHS_CONCEPTS;
import java.util.*;
public class TopologicalSortingDFS {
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

    public static void getTopologicalSorting(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i<graph.length; i++){
            if(visited[i] == false){
                helper(graph, visited, st, i);
            }
        }

        while(st.size() != 0){
            System.out.println(st.pop());
        }

    }
    private static void helper(ArrayList<edge>[] graph, boolean[] visited, Stack<Integer> st, int curr){
        visited[curr] = true;
        for(int i = 0; i<graph[curr].size(); i++){
            edge temp = graph[curr].get(i);
            if(visited[temp.dest] == false){
                helper(graph, visited, st, temp.dest);
            }
        }
        st.push(curr);
        return;
    }
    public static void main(String[] args) {
        int v = 6;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        for(int i = 0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }

        // vertex - 0

        // vertex - 1

        // vertex - 2
        graph[2].add(new edge(2, 3, 1));

        // vertex - 3
        graph[3].add(new edge(3, 1, 1));

        // vertex - 4
        graph[4].add(new edge(4, 1, 1));
        graph[4].add(new edge(4, 0, 1));

        // vertex - 5
        graph[5].add(new edge(5, 0, 1));
        graph[5].add(new edge(5, 2, 1));

        getTopologicalSorting(graph);


    }
}

















































