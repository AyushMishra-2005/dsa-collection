package GRAPHS_CONCEPTS;
import java.util.*;
public class DijkstrasAlgorithm {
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
        int n;
        int path;

        public pair(int n, int path){
            this.n = n;
            this.path = path;
        }

        @Override
        public int compareTo(pair p2){
            return this.path - p2.path;
        }
    }

    public static void Dijkstras_Algorithm(ArrayList<edge>[] graph, int src){
        boolean[] visited = new boolean[graph.length];
        int[] dist = new int[graph.length];

        for(int i = 0; i<dist.length; i++){
            if(i != src){
                dist[i] = Integer.MAX_VALUE;
            }
        }
        PriorityQueue<pair> pq = new PriorityQueue<>();
        pq.add(new pair(src, 0));
        while(pq.isEmpty() == false){
            pair curr = pq.remove();
            if(visited[curr.n] == false){
                visited[curr.n] = true;
                for(int i = 0; i<graph[curr.n].size(); i++){
                    edge temp = graph[curr.n].get(i);
                    int u = temp.src;
                    int v = temp.dest;

                    if(dist[u]+temp.wt < dist[v]){
                        dist[v] = dist[u]+temp.wt;
                        pq.add(new pair(v, dist[v])); 
                    }
                }
            }
        }

        for(int i = 0; i<dist.length; i++){
            System.out.println("The min distance of vertex "+ i + " is "+dist[i] +" from the source.");
        }

    }

    public static void main(String[] args) {
        int v = 6;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        for(int i = 0; i<v; i++){
            graph[i] = new ArrayList<edge>();
        }

        // vertex - 0
        graph[0].add(new edge(0, 1, 2));
        graph[0].add(new edge(0, 2, 4));

        // vertex - 1
        graph[1].add(new edge(1,3,7));
        graph[1].add(new edge(1,2,1));

        // vertex - 2
        graph[2].add(new edge(2,4,3));

        // vertex - 3
        graph[3].add(new edge(3, 5, 1));

        // vertex - 4
        graph[4].add(new edge(4, 3, 2));
        graph[4].add(new edge(4, 5, 5));

        // vertex - 5

        Dijkstras_Algorithm(graph, 0);


    }
}












































