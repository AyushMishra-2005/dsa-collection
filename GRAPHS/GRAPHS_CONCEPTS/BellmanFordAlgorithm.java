package GRAPHS_CONCEPTS;
import java.util.*;
public class BellmanFordAlgorithm {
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


    public static void Bellman_Ford_Algorithm(ArrayList<edge>[] graph, int source){
        int[] distance = new int[graph.length];
        for(int i = 0; i<distance.length; i++){
            if(i != source){
                distance[i] = Integer.MAX_VALUE;
            }
        }

        int V = graph.length;
        for(int i = 0; i<V-1; i++){
            for(int j = 0; j<graph[i].size(); j++){
                edge curr = graph[i].get(j);
                int u = curr.src;
                int v = curr.dest;

                if(distance[u] != Integer.MAX_VALUE && distance[u] + curr.wt < distance[v]){
                    distance[v] = distance[u] + curr.wt;
                }

            }
        }

        for(int i = 0; i<distance.length; i++){
            System.out.println(distance[i]);
        }


    }

    public static ArrayList<edge>[] makeGraph(){
        int v = 5;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        for(int i = 0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }
        
        // vertex - 0
        graph[0].add(new edge(0, 1, 2));
        graph[0].add(new edge(0, 2, 4));

        // vertex - 1
        graph[1].add(new edge(1, 2, -4));

        // vertex - 2
        graph[2].add(new edge(2, 3, 2));

        // vertex - 3
        graph[3].add(new edge(3, 4, 4));

        // vertex - 4
        graph[4].add(new edge(4, 1, -1));
        
        return graph;
    }
    public static void main(String[] args) {

        Bellman_Ford_Algorithm(makeGraph(), 0);

    }    
}

















































