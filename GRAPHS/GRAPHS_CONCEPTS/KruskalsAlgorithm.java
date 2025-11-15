/* Kruskals Algorithm used to find mst */
package GRAPHS_CONCEPTS;
import java.util.*;

public class KruskalsAlgorithm {
    static class edge implements Comparable<edge>{
        int src;
        int dest;
        int wt;
        public edge(int src, int dest, int wt){
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }

        public int compareTo(edge e){
            return this.wt - e.wt;
        }
    }
    static int[] par;
    static int[] rank;

    public static void creatSet(int n){
        par = new int[n];
        rank = new int[n];
        for(int i = 0; i<par.length; i++){
            par[i] = i;
        }
        for(int i = 0; i<par.length; i++){
            rank[i] = 0;
        }
    }

    public static int find(int x){
        if(x == par[x]){
            return x;
        }

        return par[x] = find(par[x]);
    }

    public static void union(int a, int b){
        int parA = find(a);
        int parB = find(b);

        if(rank[parA] == rank[parB]){
            par[parB] = parA; 
            rank[parA]++;
        }else if(rank[parA] > rank[parB]){
            par[parB] = parA;
        }else{
            par[parA] = parB;
        }
    }


    public static void Kruskals_Algorithm(ArrayList<edge> list, int V){
        // sorting the list according to weight
        Collections.sort(list);
        int mstCost = 0; 
        int count = 0;
        for(int i = 0; count<V-1; i++){
            edge e = list.get(i);
            int src = e.src;
            int dest = e.dest;
            int wt = e.wt;

            int parSrc = find(src);
            int parDest = find(dest);
            if(parSrc != parDest){
                union(src , dest);
                mstCost += wt;
                count++;
            }
        }

        System.out.println(mstCost);
    }
    
    public static void CreatGraph(ArrayList<edge> list){
        list.add(new edge(0, 1, 10));        
        list.add(new edge(0, 3, 30));        
        list.add(new edge(0, 2, 15));        
        list.add(new edge(1, 3, 40));        
        list.add(new edge(2, 3, 50));
        creatSet(list.size());
    }

    


    public static void main(String[] args) {
        ArrayList<edge> list = new ArrayList<>();
        CreatGraph(list);
        Kruskals_Algorithm(list, 4);
    }
}









































