package GRAPHS_CONCEPTS;
import java.util.*;
public class ArticulationPoint {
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

    public static void getArticulationPoints(ArrayList<edge>[] graph){
        // creating array for discovery Time
        int[] dt = new int[graph.length];

        // creating array for lowest Time
        int[] low = new int[graph.length];

        boolean[] visited = new boolean[graph.length];

        for(int i = 0; i<graph.length; i++){
            if(visited[i] == false){
                dfs(graph, visited, dt, low, i, -1);
            }
        }
    }
    static int time = 0;
    private static void dfs(ArrayList<edge>[] graph, boolean[] visited, int[] dt, int[] low, int curr, int parent){
        visited[curr] = true;
        ++time;
        dt[curr] = time;
        low[curr] = time;

        int children = 0;

        for(int i = 0; i<graph[curr].size(); i++){
            edge temp = graph[curr].get(i);

            if(temp.dest == parent){
                continue;
            }
            else if(visited[temp.dest] == true){
                low[curr] = Math.min(low[curr], dt[temp.dest]);
            }
            else if(visited[temp.dest] == false){
                dfs(graph, visited, dt, low, temp.dest, temp.src);
                low[curr] = Math.min(low[curr], low[temp.dest]);

                // checking the condition for case-2 and case-3
                if(parent != -1 && dt[curr] <= low[temp.dest]){
                    System.out.println("The Articulation point is : "+ curr);
                }
                children++;
            }
        }

        // checking the condition for case-1
        if(parent == -1 && children > 1){
            System.out.println("The Articulation point is : "+ curr);
        }
    }
    public static void main(String[] args) {
        int v = 5;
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

        // vertex - 4
        graph[4].add(new edge(4, 3, 0));

        getArticulationPoints(graph);
    }
}













































