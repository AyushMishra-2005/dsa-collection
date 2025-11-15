/* Creating a Adjacency List */

package GRAPHS_CONCEPTS;
import java.util.ArrayList;

public class CreatingA_Graph{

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

    public static void main(String[] args) {

        int v = 5;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v]; 
        for(int i = 0; i<v; i++){
            graph[i] = new ArrayList<edge>();
        }   

        //0 - Vertex
        graph[0].add(new edge(0, 1, 5));

        //1 - Vertex
        graph[1].add(new edge(1, 0, 5));
        graph[1].add(new edge(1, 2, 1));
        graph[1].add(new edge(1, 3, 3));

        //2 - Vertex
        graph[2].add(new edge(2, 1, 1));
        graph[2].add(new edge(2, 3, 1));
        graph[2].add(new edge(2, 4, 2));

        //3 - Vertex
        graph[3].add(new edge(3, 1, 3));
        graph[3].add(new edge(3,2,1));

        //4 - Vertex
        graph[4].add(new edge(4, 2, 2));


        // displaying nearest neighbors
        for(int i = 0; i<v; i++){
            System.out.println("Neighbors of the vertex " + graph[i].get(0).src + " are: ");
            for(int j = 0; j<graph[i].size(); j++){
                System.out.println(graph[i].get(j).dest);
            }
        }



    }
}











































