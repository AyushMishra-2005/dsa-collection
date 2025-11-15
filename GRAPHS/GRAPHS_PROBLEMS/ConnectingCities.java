/* Connecting cities with minimum cost */
package GRAPHS_PROBLEMS;
import java.util.*;

public class ConnectingCities {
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

    static class pair implements Comparable<pair>{
        int vertex;
        int weight;
        public pair(int vertex, int weight){
            this.vertex = vertex;
            this.weight = weight;
        }

        public int compareTo(pair p){
            return this.weight - p.weight;
        }
    }

    public static void findMinCost(ArrayList<edge>[] graph){
        PriorityQueue<pair> pq = new PriorityQueue<>();
        pq.add(new pair(0, 0));
        boolean[] visited = new boolean[graph.length];
        int minCost = 0;
        while(!pq.isEmpty()){
            pair curr = pq.remove();
            if(visited[curr.vertex] == false){
                visited[curr.vertex] = true;
                minCost += curr.weight;
                System.out.println(curr.weight);
                for(int i = 0; i<graph[curr.vertex].size(); i++){
                    edge temp = graph[curr.vertex].get(i);
                    pq.add(new pair(temp.dest, temp.wt));
                }
            }
        }

        System.out.println("The minimum cost of connecting the city is: "+minCost);
    }
    public static void main(String[] args) {
        int[][] cities = {{0,1,2,3,4},
                          {1,0,5,0,7},
                          {2,5,0,6,0},
                          {3,0,6,0,0},
                          {4,7,0,0,0}};
                    
        int v = cities.length;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        for(int i = 0; i<v; i++){
            graph[i] = new ArrayList<edge>();
        }
        for(int i = 0; i<cities.length; i++){
            for(int j = 0; j<cities[i].length; j++){
                int src = i;
                int dest = j;
                int wt = cities[i][j];
                if(wt != 0){
                    graph[i].add(new edge(src, dest, wt));
                }
            }
        }

        findMinCost(graph);
    }
}































