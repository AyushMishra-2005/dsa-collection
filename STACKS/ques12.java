/* min stack problem */


// /* method 1 */
// package STACKS;
// import java.util.Stack;
// class minStack{
//     Stack<Integer> st = new Stack<>();
//     Stack<Integer> min = new Stack<>();
    
//     public void push(int val){
//         if(st.size() == 0){
//             st.push(val);
//             min.push(val);
//         }else{
//             if(val > min.peek()){
//                 min.push(min.peek());
//             }else{
//                 min.push(val);
//             }
//             st.push(val);
//         }
//     }
//     public int peek(){
//         return st.peek();
//     }
//     public void pop(){
//         st.pop();
//         min.pop();  
//     }
//     public int minElement(){
//         return min.peek();
//     }
// }

// public class ques12 {
//     public static void main(String[] args) {
//         minStack obj = new minStack();
//         obj.push(7);
//         obj.push(8);
//         obj.push(5);
//         obj.push(6);
//         obj.push(3);
//         obj.push(4);
        
//         System.out.println(obj.minElement());

//         obj.pop();
//         obj.pop(); 

//         System.out.println(obj.minElement());

//     }
// }











// /* method 2 */
// package STACKS;
// import java.util.Stack;
// class dual{
//     int val;
//     int min;
//     public dual(int val, int min){
//         this.val = val;
//         this.min = min;
//     }
// }
// class minStack{
//     Stack<dual> st = new Stack<>();
//     public void push(int value){
//         if(st.size() == 0){
//             st.push(new dual(value, value));
//         }else{
//             if(st.peek().min < value){
//                 st.push(new dual(value, st.peek().min));
//             }else{
//                 st.push(new dual(value, value));
//             }
//         }
//     }
//     public int peek(){
//         return st.peek().val;
//     }
//     public void pop(){
//         st.pop();
//     }
//     public int minElement(){
//         return st.peek().min;
//     }
// }
// public class ques12{
//     public static void main(String[] args) {
//         minStack obj = new minStack();
//         obj.push(7);
//         obj.push(8);
//         obj.push(5);
//         obj.push(6);
//         obj.push(3);
//         obj.push(4);
//         System.out.println(obj.minElement());
//         obj.pop();
//         obj.pop();
//         obj.pop();
//         System.out.println(obj.minElement());
//     }
// }











/* method 3 */
package STACKS;
import java.util.Stack;
class minStack{
    Stack<Integer> st = new Stack<>();
    private int min;
    public void push(int val){
        if(st.size() == 0){
            st.push(val);
            min = val;
        }else{
            if(val>=min){
                st.push(val);
            }else{
                st.push(2*val - min);
                min = val;
            }
        }
    }
    public void pop(){
        if(st.peek()>=min){
            st.pop();
        }else{
            int oldMin = 2*min - st.peek();
            min = oldMin;
            st.pop();
        }
    }
    public int top(){
        if(st.size() == 0){
            return -1;
        }
        if(st.peek()>=min){
            return st.peek();
        }else{
            return min;
        }
    }
    public int getMin(){
        return min;
    }
}
public class ques12{
    public static void main(String[] args) {
        minStack obj = new minStack();
        obj.push(7);
        obj.push(8);
        obj.push(5);
        obj.push(6);
        obj.push(6);
        obj.push(3);
        obj.push(4);
        System.out.println(obj.getMin());
        obj.pop();
        obj.pop();
        obj.pop();
        System.out.println(obj.getMin());
        System.out.println(obj.top());
    }
}






































































