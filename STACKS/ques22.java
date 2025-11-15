/* Sliding window problem */

// package STACKS;
// import java.util.Stack;
// public class ques22 {
//     public static int[] NextGreaterElement(int[] arr, int k){
//         Stack<Integer> st = new Stack<>();
//         int[] ans = new int[arr.length];
//         st.push(arr.length - 1);
//         ans[arr.length - 1] = arr.length;
//         for(int i = 1; i<arr.length; i++){
//             while(st.size() != 0 && arr[arr.length - 1 - i] > arr[st.peek()]){
//                 st.pop();
//             }
//             if(st.size() == 0){
//                 ans[arr.length -1-i] = arr.length;
//                 st.push(arr.length - 1- i);
//             }else{
//                 if(arr[st.peek()] >= arr[arr.length - 1 - i]){
//                     ans[arr.length - 1 - i] = st.peek();
//                     st.push(arr.length - 1 - i);
//                 }else{
//                     st.push(arr.length - 1- i);
//                 }
//             }
            
//         }
//         return ans;
//     }
//     public static void maxSlindingWindow(int[] arr, int k){
//         int[] ele = NextGreaterElement(arr, k);
//         int[] ans = new int[arr.length-(k-1)];
//         int j = 0;
//         for(int i = 0 ; i < arr.length-(k-1) ; i++){
//             if(j >= i+k){
//                 j = i;
//             }
//             int max = 0;
//             while(j<k+i){
//                 max = arr[j];
//                 j = ele[j]; 
//             }
//             ans[i] = max;
//         }
//         for(int i = 0; i<arr.length-(k-1); i++){
//             System.out.println(ans[i]);
//         }
//     }
//     public static void main(String[] args) {
//         int[] arr = {1,3,-1,-3,5,3,6,7};
//         maxSlindingWindow(arr, 3);
//     }
// }

















































