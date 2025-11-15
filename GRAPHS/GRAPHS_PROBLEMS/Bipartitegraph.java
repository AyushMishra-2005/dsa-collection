package GRAPHS_PROBLEMS;
import java.util.*;

public class Bipartitegraph {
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
    public static void isBipartite(ArrayList<edge>[] graph){
        int[] color = new int[graph.length];
        Queue<Integer> qu = new LinkedList<>();

        for(int i = 0; i<color.length; i++){
            color[i] = -1;
        }
        for(int i = 0; i<graph.length; i++){
            if(color[i] == -1){
                qu.add(i);
                color[i] = 1;
                if(isBipartiteUtil(graph, color, qu) == false){
                    System.out.println(false);
                    return;
                }
            }
        }
        System.out.println(true);
    }
    private static boolean isBipartiteUtil(ArrayList<edge>[] graph,int[] color, Queue<Integer> qu){
        
        while(!qu.isEmpty()){
            int curr = qu.remove();
            for(int i = 0; i<graph[curr].size(); i++){
                edge temp = graph[curr].get(i);

                if(color[temp.dest] == color[curr]){
                    return false;
                }else if(color[temp.dest] == -1){
                    if(color[curr] == 1){
                        color[temp.dest] = 0;
                    }else{
                        color[temp.dest] = 1;
                    }
                    qu.add(temp.dest);
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int v = 5;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        for(int i = 0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }

        //0 - vertex
        graph[0].add(new edge(0, 1, 1));
        graph[0].add(new edge(0, 2, 1));

        //1 - vertex
        graph[1].add(new edge(1,0,1));
        graph[1].add(new edge(1,3,1));

        //2 - vertex
        graph[2].add(new edge(2, 0, 1));
        graph[2].add(new edge(2, 4, 1));

        //3 - vertex
        graph[3].add(new edge(3, 1, 1));
        graph[3].add(new edge(3, 4, 1));

        //4 - vertex
        graph[4].add(new edge(4, 2, 1));
        graph[4].add(new edge(4, 3, 1));

        isBipartite(graph);
        
        
    }
}









































