/* Largest area in the histogram.... */

package STACKS;
import java.util.Stack;
public class ques11 {


    private static int[] PreviousSmallestElement(int[] arr){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[arr.length];
        ans[0] = -1;
        st.push(0);
        for(int i = 0; i<arr.length; i++){
            while(st.size() != 0 && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            if(st.size() != 0 && arr[st.peek()] < arr[i]){
                ans[i] = st.peek();
                st.push(i);
            }
            if(st.size() == 0){
                ans[i] = -1;
                st.push(i);
            }
        }
        return ans;
    }



    private static int[] nextSmallestElement(int[] arr){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[arr.length];
        ans[ans.length - 1] = arr.length;
        st.push(arr.length - 1);
        for(int i = 1; i<arr.length; i++){
            while(st.size() != 0 && arr[st.peek()]>=arr[arr.length - 1 - i]){
                st.pop();
            }
            if(st.size() != 0 && arr[st.peek()]<arr[arr.length - 1 - i]){
                ans[ans.length - 1- i] = st.peek();
                st.push(arr.length -1 - i);
            }
            if(st.size() == 0){
                ans[ans.length - 1- i] = arr.length;
                st.push(arr.length - 1- i);
            }
        }
        return ans;
    }



    public static void LargestAreaHistogram(int[] arr){
        int[] prev = PreviousSmallestElement(arr);
        for(int i = 0; i<prev.length; i++){
            System.out.println(prev[i]);
        }
        int[] next = nextSmallestElement(arr);
        for(int i = 0; i<prev.length; i++){
            System.out.println(next[i]);
        }
        int[] ans = new int[arr.length];
        for(int i = 0; i<arr.length; i++){
            ans[i] = (next[i] - prev[i] - 1) * arr[i];
        }
        for(int i = 0; i<arr.length; i++){
            System.out.println(ans[i]);
        }

        int max = ans[0];
        for(int i = 0; i<ans.length; i++){
            if(max<ans[i]){
                max = ans[i];
            }
        }
        System.out.println("Maximum area in the histogram is : "+ max);

    }
    public static void main(String[] args) {
        int[] arr = {5,2,4,6,3,5};
        LargestAreaHistogram(arr);
    }
}



















































