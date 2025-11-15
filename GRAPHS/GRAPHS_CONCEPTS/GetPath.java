/* find all paths from source to target in directed graphs */

package GRAPHS_CONCEPTS;
import java.util.*;
public class GetPath {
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

    public static void getPath(ArrayList<edge>[] graph){
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the source: ");
        int source = sc.nextInt();
        System.out.println("Enter the target: ");
        int target = sc.nextInt();
        helper(graph, source, target, ""+source);
    }
    private static void helper(ArrayList<edge>[] graph,int source, int target, String path){
        if(source == target){
            System.out.println(path);
            return;
        }

        for(int i = 0; i<graph[source].size(); i++){
            edge e = graph[source].get(i);
            helper(graph, e.dest, target, path+e.dest);
            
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
        graph[0].add(new edge(0, 3, 1));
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

        getPath(graph);
    }
}


















































