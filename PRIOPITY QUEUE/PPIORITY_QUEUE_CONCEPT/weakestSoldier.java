import java.util.*;
public class weakestSoldier {
    static class row implements Comparable<row>{
        int idx;
        int soldier;
        public row(int idx, int soldier){
            this.idx = idx;
            this.soldier = soldier;
        }

        @Override
        public int compareTo(row r){
            if(this.soldier == r.soldier){
                return this.idx - r.idx;
            }
            return this.soldier - r.soldier;
        }

    }
    public static void main(String[] args) {
        int[][] arr = {{1,0,0,0},
                       {1,1,1,1},
                       {1,0,0,0},
                       {1,0,0,0}};
        int k = 2;
        PriorityQueue<row> pq = new PriorityQueue<>();
        for(int i = 0; i<arr.length; i++){
            int soldier = 0;
            for(int j = 0; j<arr[i].length; j++){
                if(arr[i][j] == 1){
                    soldier++;
                }
            }
            pq.add(new row(i, soldier));
        }

        System.out.println("First two Weakest rows are: ");
        for(int i = 0; i<k; i++){
            row temp = pq.remove();
            System.out.println("R"+temp.idx);
        }
        
    }
}






































