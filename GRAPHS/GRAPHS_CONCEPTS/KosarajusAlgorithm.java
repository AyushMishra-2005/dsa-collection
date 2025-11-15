/* Strongly Connected components using Kosaraju's Algorithm */

package GRAPHS_CONCEPTS;
import java.util.*;
public class KosarajusAlgorithm {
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


    // step-1 (get nodes int the stack using topological sorting)
    static Stack<Integer> st;
    public static void TopologicalSorting(ArrayList<edge>[] graph){
        st = new Stack<>();
        boolean[] visited = new boolean[graph.length];
        for(int i = 0; i<graph.length; i++){
            if(visited[i] == false){
                helper(graph, visited, i);
            }
        }
    }
    private static void helper(ArrayList<edge>[] graph, boolean[] visited, int curr){
        visited[curr] = true;
        for(int i = 0; i<graph[curr].size(); i++){
            edge temp = graph[curr].get(i);
            if(visited[temp.dest] == false){
                helper(graph, visited, temp.dest);
            }
        }
        st.push(curr);
        return;
    }    


    // step-2 (Transpose the graph)
    public static void Transpose(ArrayList<edge>[] graph){
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] TransGraph = new ArrayList[graph.length];
        for(int i = 0; i<graph.length; i++){
            TransGraph[i] = new ArrayList<>();
        }
        for(int i = 0; i<graph.length; i++){
            for(int j = 0; j<graph[i].size(); j++){
                edge temp = graph[i].get(j);
                int src = temp.src;
                int dest = temp.dest;
                int wt = temp.wt;

                TransGraph[dest].add(new edge(dest, src, wt));
            }
        }

        reverseDFS(TransGraph);
    }


    // step-3 (Do DFS according to the stack nodes on the transposed graph)
    static int count = 0;
    public static void reverseDFS(ArrayList<edge>[] TransGraph){
        boolean[] visited = new boolean[TransGraph.length];
        while(!st.isEmpty()){
            if(visited[st.peek()] == false){
                System.out.print("SCC -> ");
                helper2(TransGraph, visited, st.pop());
                System.out.println();
                count++;
            }else{
                st.pop();
            }
        }
    }
    private static void helper2(ArrayList<edge>[] TransGraph, boolean[] visited, int curr){
        visited[curr] = true;
        System.out.print(curr+" ");
        for(int i = 0; i<TransGraph[curr].size(); i++){
            edge temp = TransGraph[curr].get(i);
            if(visited[temp.dest] == false){
                helper2(TransGraph, visited, temp.dest);
            }
        }
    }


    public static void Kosarajus_Algorithm(ArrayList<edge>[] graph){
        TopologicalSorting(graph);
        System.out.println("The elements of the stack is : "+st);
        Transpose(graph);
        System.out.println("The SST of the given graph is: "+count);
    }

    public static void main(String[] args) {
        int V = 5;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[5];
        for(int i = 0; i<V; i++){
            graph[i] = new ArrayList<edge>();
        }

        // vertex 0
        int wt = 0;
        graph[0].add(new edge(0, 2, wt));
        graph[0].add(new edge(0, 3, wt));

        // vertex 1
        graph[1].add(new edge(1, 0, wt));

        // vertex 2
        graph[2].add(new edge(2, 1, wt));

        // vertex 3
        graph[3].add(new edge(3, 4, wt));

        // vertex 4
        Kosarajus_Algorithm(graph);

    }
}










































