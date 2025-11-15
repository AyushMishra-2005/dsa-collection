/* Disjoint set Data Stracture */

package GRAPHS_PROBLEMS;

public class DisjointSetDS {
    static int[] parent;
    static int[] rank;
    public static void Disjoint_SetDS(int n){
        parent = new int[n];
        rank = new int[n];
        for(int i = 0; i<parent.length; i++){
            parent[i] = i;
        }

        for(int i = 0; i<rank.length; i++){
            rank[i] = 0;
        }
    }

    public static void union(int a, int b){
        int parA = find(a);
        int parB = find(b);
        if(rank[parA] > rank[parB]){
            parent[parB] = parA;
        }else if(rank[parA] == rank[parB]){
            rank[parA]++;
            parent[parB] = parA;
        }else{
            parent[parA] = parB;
        }
    }


    public static int find(int x){
        return find(parent, rank, x);
    }   
    private static int find(int[] parent, int[] rank, int n){
        if(n == parent[n]){
            return n;
        }

        return parent[n] = find(parent, rank, parent[n]);
    }


    public static void display(){
        System.out.println("The parent set is: ");
        for(int i = 0; i<parent.length; i++){
            System.out.println(parent[i]);
        }

        System.out.println("The rank set is: ");
        for(int i = 0; i<parent.length; i++){
            System.out.println(rank[i]);
        }
    }   
    public static void main(String[] args) {
        Disjoint_SetDS(8);
        union(1, 3);
        System.out.println("Parent of 3 is: "+find(3));
        union(2, 4);
        union(3, 6);
        union(1, 4);
        System.out.println("Parent of 3 is: "+find(3));
        union(1, 5);

        display();

    }
}

















































