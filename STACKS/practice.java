// package STACKS;
// import java.util.Scanner;
// import java.util.Stack;
// public class practice {
//     public static boolean checkBalance(String ex){
//         Stack<Character> st = new Stack<>();
//         for(int i = 0; i<ex.length(); i++){
//             char x = ex.charAt(i);
//             if(x == '(' || x == '[' || x == '{'){
//                 st.push(x);
//                 continue;
//             }
//             else if(st.size() == 0 && (x == ')' || x == ']' || x == '}')){
//                 return false;
//             }else{
//                 if(x == ')' && st.peek() == '('){
//                     st.pop();
//                 }
//                 else if(x == '}' && st.peek() == '{'){
//                     st.pop();
//                 }
//                 else if(x == ']' && st.peek() == '['){
//                     st.pop();
//                 }else{
//                     return false;
//                 }
//             }
//         }
//         if(st.size() > 0){
//             System.out.println("*");
//             return false;
//         }
//         return true;

//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String ex = sc.nextLine();
//         System.out.println(checkBalance(ex));
//     }
// }




// package STACKS;
// import java.util.Stack;
// public class practice{
//     public static void removeSubsequence(int[] arr){
//         Stack<Integer> st = new Stack<>();
//         for(int i = 0; i<arr.length; i++){
//             if(st.size() == 0 || st.peek() != arr[i]){
//                 st.push(arr[i]);
//             }else if(st.peek() == arr[i]){
//                 if(i == arr.length - 1 || arr[i] != arr[i+1]){
//                     st.pop();
//                 }
//             }
//         }   
//         System.out.println(st);
//     }
//     public static void main(String[] args) {
//         int[] arr = {1,2,2,3,10,10,10,10,4,4,4,5,6,6,7};
//         removeSubsequence(arr);
        
//     }
// }



// package STACKS;
// import java.util.Stack;
// public class practice{
//     public static void prevGreaterElemet(int[] arr){
//         Stack<Integer> st = new Stack<>();
//         int[] ans = new int[arr.length];
//         st.push(arr[0]);
//         ans[0] = -1;
//         for(int i = 1; i<arr.length; i++){
//             while(st.size() != 0 && st.peek()<arr[i]){
//                 st.pop();
//             }
//             if(st.peek()>arr[i]){
//                 ans[i] = st.peek();
//             }else{
//                 ans[i] = -1;
//             }
//             st.push(arr[i]);
//         }
//         for(int i = 0; i<ans.length; i++){
//             System.out.println(ans[i]);
//         }
//     }
//     public static void nextGreaterElement(int[] arr){
//         Stack<Integer> st = new Stack<>();
//         int[] ans = new int[arr.length];
//         ans[ans.length - 1] = -1;
//         st.push(arr[arr.length-1]);
//         for(int i = 0; i<arr.length-1; i++){
//             int x = arr[arr.length - 2 - i];
//             while(st.size() != 0 && x>st.peek()){
//                 st.pop();
//             }
//             if(st.size() == 0){
//                 ans[ans.length - 2 - i] = -1;
//             }else{
//                 ans[ans.length - 2 - i] = st.peek();
               
//             }
//             st.push(x);
//         }
//         for(int i = 0; i<ans.length; i++){
//             System.out.println(ans[i]);
//         }
//     }
//     public static void main(String[] args) {
//         // int[] arr = {1,3,2,1,8,6,3,4};
//         // nextGreaterElement(arr);

//         int[] arr1 = {100,80,60,70,60,75,85};
//         prevGreaterElemet(arr1);
//     }
// }



// // previous greater element
// package STACKS;
// import java.util.Stack;
// public class practice{
//     public static void prevGreaterElement(int[] arr){
//         Stack<Integer> st = new Stack<>();
//         int[] ans = new int[arr.length];
//         ans[0] = -1;
//         st.push(arr[0]);
//         for(int i = 0; i<arr.length; i++){
//             while(st.size() != 0 && st.peek()<arr[i]){
//                 st.pop();
//             }
//             if(st.size() != 0 && st.peek()>arr[i]){
//                 ans[i] = st.peek();
//                 st.push(arr[i]);
//             }
//             if(st.size() == 0){
//                 ans[i] = -1;
//                 st.push(arr[i]);
//             }
            
//         }
//         for(int i = 0 ; i<ans.length; i++){
//             System.out.println(ans[i]);
//         }
//     }
//     public static void main(String[] args) {
//         int[] arr = {100,80,60,70,60,75,85,120};
//         prevGreaterElement(arr);
//     }
// }



package STACKS;
class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
 






































