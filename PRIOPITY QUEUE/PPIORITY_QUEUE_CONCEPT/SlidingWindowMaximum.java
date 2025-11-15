import java.util.*;
public class SlidingWindowMaximum {
    static class window implements Comparable<window>{
        int idx;
        int val;
        public window(int idx, int val){
            this.idx = idx;
            this.val = val;
        }

        public int compareTo(window w){
            return w.val - this.val;
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,3,-1,-3,5,3,6,7};
        int k = 3;
        int n = arr.length;
        int[] ans = new int[n-k+1];
        PriorityQueue<window> pq = new PriorityQueue<>();
        
        for(int i = 0; i<k; i++){
            pq.add(new window(i, arr[i]));
        }
        
        ans[0] = pq.peek().val;
        int j = 1;
        
        for(int i = k; i<arr.length; i++){
            while(pq.size() > 0 && pq.peek().idx <= (i-k)){
                pq.remove();
            }
            pq.add(new window(i, arr[i]));
            ans[j] = pq.peek().val;
            j++;
        }

        for(int i = 0; i<ans.length; i++){
            System.out.println(ans[i]);
        }
    }
}















































