/*Remove all repeating elements form the array */

package STACKS;

// import java.util.Stack;


// public class ques5 {
//     public static int[] remove(int[] arr){
//         Stack<Integer> st = new Stack<>();
//         for(int i = 0; i<arr.length; i++){
//             if(st.size() == 0 || st.peek() != arr[i]){
//                 st.push(arr[i]);
//             }
//             else if(arr[i] == st.peek()){
//                 if(i == arr.length-1 || arr[i] != arr[i+1]){
//                     st.pop();
//                 }
//             }
//         }

//         int[] ans = new int[st.size()];
//         for(int i = 0; i<ans.length; i++){
//             ans[i] = st.pop();
//         }
//         return ans;
//     }
    
//     public static void main(String[] args) {
//         int[] arr = {1,2,2,3,10,10,10,4,4,4,5,6,6,7};
//         int[] x = remove(arr);

//         for(int i = 0; i<x.length; i++){
//             System.out.println(x[i]);
//         }
//     }
// }




import java.util.Stack;
public class ques5{
    public static int[] remove(int[] arr){
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i<arr.length; i++){
            if(st.size() == 0 || st.peek() != arr[i]){
                st.push(arr[i]);
            }  
            else if(st.peek() == arr[i]){
                if(i == arr.length-1 || arr[i] != arr[i+1]){
                    st.pop();
                }
            }
        }
        int[] ans = new int[st.size()];
        for(int i = 0; i<ans.length; i++){
            ans[i] = st.pop();
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,10,10,10,4,4,4,5,6,6,7};
        arr = remove(arr);
        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}












































































