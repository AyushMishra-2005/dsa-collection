/* Find the previous smaller element */

// package STACKS;
// import java.util.Stack;
// public class ques10 {
//     public static void prevSmallerElement(int[] arr){
//         Stack<Integer> st = new Stack<>();
//         int[] ans = new int[arr.length];
//         ans[0] = -1;
//         st.push(arr[0]); 
//         for(int i = 0; i<arr.length; i++){
//             while(st.size() != 0 && st.peek()>arr[i]){
//                 st.pop();
//             }
//             if(st.size() != 0 && st.peek()<arr[i]){
//                 ans[i] = st.peek();
//                 st.push(arr[i]);
//             }
//             if(st.size() == 0){
//                 ans[i] = -1;
//                 st.push(arr[i]);
//             }
//         }
//         for(int i = 0; i<arr.length; i++){
//             System.out.println(ans[i]);
//         }
//     }
//     public static void main(String[] args) {
//         int[] arr = {5,2,4,6,3,5};
//         prevSmallerElement(arr);
//     }
// }






/* Find the index of previous smaller  */



package STACKS;
import java.util.Stack;
public class ques10 {
    public static void prevSmallerElement(int[] arr){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[arr.length];
        ans[0] = -1;
        st.push(arr[0]); 
        for(int i = 0; i<arr.length; i++){
            while(st.size() != 0 && arr[st.peek()]>arr[i]){
                st.pop();
            }
            if(st.size() != 0 && arr[st.peek()]<arr[i]){
                ans[i] = st.peek();
                st.push(i);
            }
            if(st.size() == 0){
                ans[i] = -1;
                st.push(i);
            }
        }
        for(int i = 0; i<arr.length; i++){
            System.out.println(ans[i]);
        }
    }
    public static void main(String[] args) {
        int[] arr = {5,2,4,6,3,5};
        prevSmallerElement(arr);
    }
}















































