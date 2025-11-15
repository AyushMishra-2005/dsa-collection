package Practice;
import java.util.*;
public class file1 {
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

    public static void bfs(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        for(int i = 0; i<graph.length; i++){
            if(visited[i] == false){
                helperBFS(graph, visited, i);
            }
        }
    }
    public static void helperBFS(ArrayList<edge>[] graph, boolean[] visited, int st){
        Queue<Integer> qu = new LinkedList<>();
        qu.add(st);
        
        while(!qu.isEmpty()){
            int curr = qu.remove();
            if(visited[curr] == false){
                System.out.print(curr+" ");
                visited[curr] = true;
                for(int i = 0; i<graph[curr].size(); i++){
                    if(visited[graph[curr].get(i).dest] == false){
                        qu.add(graph[curr].get(i).dest);
                    }
                }
            }
        }
    }


    public static void dfs(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        for(int i = 0; i<graph.length; i++){
            if(visited[i] == false){
                helper(graph, visited, i);
            }
        }
    }
    public static void helper(ArrayList<edge>[] graph, boolean[] visited, int curr){
        visited[curr] = true;
        System.out.print(curr+" ");
        for(int i = 0; i<graph[curr].size(); i++){
            edge temp = graph[curr].get(i);
            if(visited[temp.dest] == false){
                helper(graph, visited, temp.dest);
            }
        }
    }
    
    static int count = 0;
    public static void cycleDetection(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        for(int i = 0; i<graph.length; i++){
            if(visited[i] == false){
                helperCycleDetection(graph, visited, i, -1);
            }
        }
        
        System.out.println(count);
    }
    private static boolean helperCycleDetection(ArrayList<edge>[] graph, boolean[] visited, int curr, int par){
        visited[curr] = true;
        for(int i = 0; i<graph[curr].size(); i++){
            edge temp = graph[curr].get(i);
            if(visited[temp.dest] == true && par != temp.dest){
                count++;
                return true;
            }
            else if(visited[temp.dest] == false){
                return helperCycleDetection(graph, visited, temp.dest, curr);
            }
        }
        return false;
    }


    public static void allPath(ArrayList<edge>[] graph, int source, int target){
        boolean[] visited = new boolean[graph.length];
        helperAllPath(graph, visited, source, target, "");

    }
    public static void helperAllPath(ArrayList<edge>[] graph, boolean[] visited, int source, int target, String path){
        if(source == target){
            System.out.println(path+target);
            path = "";
        }
        for(int i = 0; i<graph[source].size(); i++){
            edge temp = graph[source].get(i);
            if(visited[temp.dest] == false){
                visited[source] = true;
                helperAllPath(graph, visited, temp.dest, target, path+source);
                visited[source] = false;
            }
        }
    }


    public static void detectCycleDirected(ArrayList<edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        boolean[] stack = new boolean[graph.length];
        helperDirected(graph, visited, stack, 0);
        
    }
    public static boolean helperDirected(ArrayList<edge>[] graph, boolean[] visited, boolean[] stack, int curr){
        visited[curr] = true;
        stack[curr] = true;
        for(int i = 0; i<graph[curr].size(); i++){
            edge temp = graph[curr].get(i);
            if(stack[temp.dest] == true){
                return true;
            }
            else if(visited[temp.dest] == false){
                if(helperDirected(graph, visited, stack, temp.dest) == true){
                    return true;
                }
            }
        }   
        stack[curr] = false;
        return false;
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
        int v = 7;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        for(int i = 0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }

        //vertex 0
        graph[0].add(new edge(0, 1, 0));
        graph[0].add(new edge(0, 2, 0));

        //vertex 1
        graph[1].add(new edge(1, 0, 0));
        graph[1].add(new edge(1, 3, 0));

        //vertex 2
        graph[2].add(new edge(2, 0,0));
        graph[2].add(new edge(2, 4,0));

        //vertex 3
        graph[3].add(new edge(3, 1, 0));
        graph[3].add(new edge(3, 4, 0));
        graph[3].add(new edge(3, 5, 0));

        //vertex 4
        graph[4].add(new edge(4, 2, 0));
        graph[4].add(new edge(4, 3, 0));
        graph[4].add(new edge(4, 5, 0));

        //vertex 5
        graph[5].add(new edge(5, 3, 0));
        graph[5].add(new edge(5, 4, 0));
        graph[5].add(new edge(5, 6, 0));

        //vertex 6
        graph[6].add(new edge(6, 5, 0));

        // bfs(graph);
        // System.out.println();
        // dfs(graph);
        // System.out.println();
        // cycleDetection(graph);


        // allPath(graph, 0, 5);
        primsAlgorithm(graph);

    }
}







































