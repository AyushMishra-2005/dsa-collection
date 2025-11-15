/* First negative in each Window of size 'k' */

import java.util.LinkedList;
import java.util.Queue;
public class ques3 {
    public static void findWindow(int[] arr, int k){
        Queue<Integer> q = new LinkedList<>();
        int[] ans = new int[arr.length - (k-1)];
        for(int i = 0; i<arr.length; i++){
            if(arr[i] < 0){
                q.add(i);
            }
        }

        for(int i = 0; i<arr.length - (k-1); i++){
            if(q.size() > 0 && q.peek()<i){
                q.remove();
            }
            if(q.size() > 0 && q.peek()>=i && q.peek()<=i+k-1){
                ans[i] = arr[q.peek()];
            }
        }
        for(int i =0; i<ans.length; i++){
            System.out.println(ans[i]);
        }
    }
    public static void main(String[] args) {
        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        findWindow(arr, 3);
    }
}




















































