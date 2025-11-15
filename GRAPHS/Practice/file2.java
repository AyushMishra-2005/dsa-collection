package Practice;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class file2 {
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

    public static class pair implements Comparable<pair>{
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

    public static void dijkstarsAlgorithm(ArrayList<edge>[] graph, int src){
        boolean[] visited = new boolean[graph.length];
        int[] dist = new int[graph.length];
        for(int i = 1; i<graph.length; i++){
            dist[i] = Integer.MAX_VALUE;
        }
        PriorityQueue<pair> pq = new PriorityQueue<>();
        pq.add(new pair(src, 0));

        while(!pq.isEmpty()){
            pair temp = pq.remove();
            if(visited[temp.n] == false){
                visited[temp.n] = true;
                for(int i = 0; i<graph[temp.n].size(); i++){
                    edge curr = graph[temp.n].get(i);
                    if(dist[curr.src] + curr.wt < dist[curr.dest]){
                        dist[curr.dest] = dist[curr.src] + curr.wt;
                        pq.add(new pair(curr.dest, dist[curr.dest]));
                    }
                }
            }
        }
    
        for(int i = 0; i<dist.length; i++){
            System.out.println(dist[i]);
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

        // dijkstarsAlgorithm(graph,0);
    }
}




































































