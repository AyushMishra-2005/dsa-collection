// stock span problem....


package STACKS;
import java.util.Stack;
public class ques7 {
    public static int[] prevGreater(int[] arr){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[arr.length];
        st.push(0);
        ans[0] = 1;
        for(int i = 1; i<arr.length; i++){
            while(st.size() != 0 && arr[st.peek()]<arr[i]){
                st.pop();
            }
            if(arr[st.peek()]<arr[i]){
                ans[i] = 1;
            }else{
                ans[i] = i-st.peek();
            }
            st.push(i);
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {100,80,60,70,60,75,85};
        arr = prevGreater(arr);
        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
        
    }
}





























































