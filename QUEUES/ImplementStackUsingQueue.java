/* Implementation of stack using queue */

// /* Method 1 */
// import java.util.*;
// class myStack{
//     Queue<Integer> q = new LinkedList<>();
//     public void push(int element){
//         q.add(element);
//     }

//     public int remove(){
//         int i = 0;
//         while(i<q.size()-1){
//             q.add(q.remove());
//             i++;
//         }
//         int x = q.peek();
//         q.remove();
//         return x;
//     }

//     public int size(){
//         return q.size();
//     }

//     public int peek(){
//         int i = 0;
//         for(Integer x : q){
//             if(i == q.size()-1){
//                 return x;
//             }
//             i++;
//         }
//         return -1;
//     }

//     public boolean isEmpty(){
//         if(q.size() == 0){
//             return true;
//         }
//         return false;
//     }

//     public void display(){
//         System.out.println(q);
//         for(var x : q){
//             System.out.println(x);
//         }
//     }
// }
// public class ImplementStackUsingQueue {
//     public static void main(String[] args) {
//         myStack st = new myStack();
//         st.push(1);
//         st.push(2);
//         st.push(3);
//         st.push(4);
//         st.push(5);
//         st.remove();
//         st.remove();
//         st.remove();
        
//         System.out.println(st.peek());
//         st.display();
//     }
// }





/* Method 2 */
import java.util.LinkedList;
import java.util.Queue;
class myStack{
    Queue<Integer> q = new LinkedList<>();
    public void push(int element){
        if(q.size() == 0){
            q.add(element);
        }else{
            q.add(element);
            int i = 0;
            while(i < q.size()-2){
                q.add(q.remove());
                i++;
            }
        }
    }

    public int remove(){
        return q.remove();
    }

    public int size(){
        return q.size();
    }

    public int peek(){
        return q.peek();
    }

    public boolean isEmpty(){
        if(q.size() == 0){
            return true;
        }
        return false;
    }

    public void display(){
        System.out.println(q);
        for(var x : q){
            System.out.println(x);
        }
    }
    
}

public class ImplementStackUsingQueue{
    public static void main(String[] args) {
        myStack st = new myStack();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        // st.remove();
        // st.remove();
        // st.remove();
        
        System.out.println(st.peek());
        st.display();
    }
}























































