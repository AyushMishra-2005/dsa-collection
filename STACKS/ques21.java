/* Celebrity Problem */

package STACKS;
import java.util.Stack;
public class ques21 {
    
    public static int findCelebrity(int[][] arr , int n){
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i<n; i++){
            st.push(i);
        }
        while(st.size()>1){
            int v1 = st.pop();
            int v2 = st.pop();
            if(arr[v1][v2] == 0){
                st.push(v1);
            }
            else if(arr[v2][v1] == 0){
                st.push(v2);
            }
        }
        if(st.size() == 0){
            return -1;
        }
        for(int i = 0 ; i<arr.length; i++){
            if(i == st.peek()){
                continue;
            }
            if(arr[i][st.peek()] == 0){
                return -1;
            } 
            if(arr[st.peek()][i] == 1){
                return -1;
            }
        }
        return st.peek();
    }
    public static void main(String[] args) {
        int[][] arr = {{0,0,0},{1,0,0},{1,0,0}};
        System.out.println(findCelebrity(arr, arr.length));
    }
}



















































