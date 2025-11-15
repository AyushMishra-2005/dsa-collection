package GRAPHS_CONCEPTS;
import java.util.*;
public class TopologicalSortingBFS {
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

    public static void calcIndegree(ArrayList<edge>[] graph, int[] indegree){
        for(int i = 0; i<graph.length; i++){
            for(int j = 0; j<graph[i].size(); j++){
                edge e = graph[i].get(j);
                indegree[e.dest]++;
            }
        }
        System.out.println("Displaying the indegree array: ");
        for(int i = 0; i<indegree.length; i++){
            System.out.println(indegree[i]);
        }
    }

    public static void Topological_Sorting_BFS(ArrayList<edge>[] graph){

        int[] indegree = new int[graph.length];
        calcIndegree(graph, indegree);

        Queue<Integer> qu = new LinkedList<>();

        for(int i = 0; i<indegree.length; i++){
            if(indegree[i] == 0){
                qu.add(i);
            }
        }
        System.out.println("Displaying the Topologically sorted elements: ");
        while(qu.size() != 0){
            int curr = qu.remove();
            System.err.print(curr+" ");

            for(int i = 0; i<graph[curr].size(); i++){
                edge e = graph[curr].get(i);
                indegree[e.dest]--;
                if(indegree[e.dest] == 0){
                    qu.add(e.dest);
                }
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

        Topological_Sorting_BFS(graph);
    }
}










































