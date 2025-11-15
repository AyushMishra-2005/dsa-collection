package Practice;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class file3 {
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
        int dist;
        public pair(int n, int dist){
            this.n = n;
            this.dist = dist;
        }

        @Override
        public int compareTo(pair p){
            return this.dist - p.dist;
        }
    }
    public static void primsAlgorithm(ArrayList<edge>[] graph){
        PriorityQueue<pair> pq = new PriorityQueue<>();
        boolean[] visited = new boolean[graph.length];
        pq.add(new pair(0, 0));
        int cost = 0;
        while(!pq.isEmpty()){
            pair curr = pq.remove();
            if(visited[curr.n] == false){
                visited[curr.n] = true;
                cost += curr.dist;
                for(int i = 0; i<graph[curr.n].size(); i++){
                    edge temp = graph[curr.n].get(i);
                    if(visited[temp.dest] == false){
                        pq.add(new pair(temp.dest, temp.wt));
                    }
                }
            }
        }
        System.out.println(cost);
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

        primsAlgorithm(graph);

    }
}






























