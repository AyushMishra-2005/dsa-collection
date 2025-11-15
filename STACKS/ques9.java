/* Find the next smaller element */

package STACKS;
import java.util.Stack;
public class ques9 {
    public static void nextSmallerElement(int[] arr){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[arr.length];
        ans[ans.length - 1] = -1;
        st.push(arr[arr.length - 1]);
        for(int i = 1; i<arr.length; i++){
            while(st.size() != 0 && st.peek()>arr[arr.length - 1 - i]){
                st.pop();
            }
            if(st.size() != 0 && st.peek()<arr[arr.length - 1 - i]){
                ans[arr.length - 1 - i] = st.peek();
                st.push(arr[arr.length - 1 - i]);
            }
            if(st.size() == 0){
                ans[arr.length - 1 - i] = -1;
                st.push(arr[arr.length - 1 - i]);
            }
        }
        for(int i = 0; i<arr.length; i++){
            System.out.println(ans[i]);
        }
    }
    public static void main(String[] args) {
        int[] arr = {5,2,4,6,3,5,1};
        nextSmallerElement(arr);
    }
}




/* find the index of the next smaller element */


// package STACKS;
// import java.util.Stack;
// public class ques9 {
//     public static void nextSmallerElement(int[] arr){
//         Stack<Integer> st = new Stack<>();
//         int[] ans = new int[arr.length];
//         ans[ans.length - 1] = -1;
//         st.push(arr[arr.length - 1]);
//         for(int i = 1; i<arr.length; i++){
//             while(st.size() != 0 && arr[st.peek()]>arr[arr.length - 1 - i]){
//                 st.pop();
//             }
//             if(st.size() != 0 && arr[st.peek()]<arr[arr.length - 1 - i]){
//                 ans[arr.length - 1 - i] = st.peek();
//                 st.push(arr.length - 1 - i);
//             }
//             if(st.size() == 0){
//                 ans[arr.length - 1 - i] = -1;
//                 st.push(arr.length - 1 - i);
//             }
//         }
//         for(int i = 0; i<arr.length; i++){
//             System.out.println(ans[i]);
//         }
//     }
//     public static void main(String[] args) {
//         int[] arr = {5,2,4,6,3,5};
//         nextSmallerElement(arr);
//     }
// }



































