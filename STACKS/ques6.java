// Next greater element(method 1)....

package STACKS;

import java.util.Stack;

public class ques6 {
    public static int[] greaterEle(int arr[]){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[arr.length];
        st.push(arr[arr.length-1]);
        ans[arr.length-1] = -1;
        for(int i = arr.length-2; i>=0; i--){
            
            while(st.size() != 0 && st.peek()<arr[i]){
                st.pop();
            }
            if(st.size() ==0){
                ans[i] = -1;
            }
            else{
                ans[i] = st.peek();
            }
            st.push(arr[i]);
        }
        return ans;

    }
    public static void main(String[] args) {
        int[] arr = {5,2,4,6,3,5};
        arr = greaterEle(arr);
        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }    
}








// //Next greater element(method 2)....
// package STACKS;

// import java.util.Stack;
// public class ques6{
//     public static int[] greaterEle(int[] arr){
      
//     }
//     public static void main(String[] args) {
//         int[] arr = {1,8,5,3,2,1,6,3,4};
        
//     }
// }











































































