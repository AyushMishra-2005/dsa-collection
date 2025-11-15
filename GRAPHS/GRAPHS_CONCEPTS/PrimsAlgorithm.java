/* Prims algorithm is used to find mst */

package GRAPHS_CONCEPTS;
import java.util.*;
public class PrimsAlgorithm {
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
        int source;
        int weight;
        public pair(int source, int weight){
            this.source = source;
            this.weight = weight;
        }

        @Override
        public int compareTo(pair p){
            return this.weight - p.weight;
        }

    }
    public static void mst(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        PriorityQueue<pair> pq = new PriorityQueue<>();
        pq.add(new pair(0, 0));
        int finalCost = 0;
        while(!pq.isEmpty()){
            pair curr = pq.remove();
            if(!visited[curr.source]){
                visited[curr.source] = true;
                finalCost += curr.weight;

                System.out.println(curr.weight);

                for(int i = 0; i<graph[curr.source].size(); i++){
                    edge temp = graph[curr.source].get(i);
                    pq.add(new pair(temp.dest, temp.wt));
                }
            }
        }

        System.out.println("Final cost of mst is = "+finalCost);
    }

    public static void main(String[] args) {
        int v = 4;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        for(int i = 0; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        // vertex 0
        graph[0].add(new edge(0, 1, 10));
        graph[0].add(new edge(0, 3, 30));
        graph[0].add(new edge(0, 2, 15));

        // vertex 1
        graph[1].add(new edge(1,0,10));
        graph[1].add(new edge(1,3,40));

        // vertex 2
        graph[2].add(new edge(2, 0, 15));
        graph[2].add(new edge(2, 3, 50));

        // vertex 3
        graph[3].add(new edge(3, 1, 40));
        graph[3].add(new edge(3, 0, 30));
        graph[3].add(new edge(3, 2, 50));

        mst(graph);

    }
}
















































