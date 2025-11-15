/* Cheapest flights within k stops */

package GRAPHS_PROBLEMS;
import java.util.*;
public class FlightProblem {
    static class edge{
        int src;
        int dest;
        int cost;
        public edge(int src, int dest, int cost){
            this.src = src;
            this.dest = dest;
            this.cost = cost;
        }
    }
    static class pair{
        int vertex;
        int cost;
        int stops;
        public pair(int vertex, int cost, int stops){
            this.vertex = vertex;
            this.cost = cost;
            this.stops = stops;
        }
    }

    public static int CheapestFlight(ArrayList<edge>[] graphs, int src, int dest, int k){
        int[] dist = new int[graphs.length];
        for(int i = 0; i<dist.length; i++){
            if(i == src){
                dist[src] = 0;
            }else{
                dist[i] = Integer.MAX_VALUE;
            }
        }
        Queue<pair> qu = new LinkedList<>();
        qu.add(new pair(0,0,0));
        while(!qu.isEmpty()){
            pair temp = qu.remove();
            if(temp.stops > k){
                continue;
            }
            for(int i = 0; i<graphs[temp.vertex].size(); i++){
                edge t = graphs[temp.vertex].get(i);
                int v = t.dest;

                if(temp.cost + t.cost < dist[v] && temp.stops <= k){
                    dist[v] = temp.cost + t.cost;
                    qu.add(new pair(v, dist[v], temp.stops+1));
                }
            }
        }

        if(dist[dest] == Integer.MAX_VALUE){
            return -1;
        }else{
            return dist[dest];
        }
    }
    public static void main(String[] args) {
        int v = 4;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        for(int i = 0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }

        // vertex - 0
        graph[0].add(new edge(0, 1, 100));

        // vertex - 1
        graph[1].add(new edge(1, 2, 100));
        graph[1].add(new edge(1, 3, 600));

        // vertex - 2
        graph[2].add(new edge(2, 3, 200));
        graph[2].add(new edge(2, 0, 100));

        // vertex - 3

        System.out.println(CheapestFlight(graph, 0, 3, 1));

    }
}































