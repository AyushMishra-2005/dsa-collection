package STACKS;

import java.util.Stack;

public class ques1 {

    // Making a metod to insert an element in stack at a given index....
    public static Stack<Integer> insert(Stack<Integer> st, int ele, int idx){
        Stack<Integer> temp = new Stack<>();
        while(st.size()>idx){
            int x = st.pop();
            temp.push(x);
        }
        st.push(ele);
        while(temp.size()>0){
            st.push(temp.pop());
        }
        return st;
    }

    //deleting an element from the Stack at a given index....
    public static Stack<Integer> delete(Stack<Integer> st , int idx){
        Stack<Integer> temp = new Stack<>();
        while(st.size() > idx+1){
            temp.push(st.pop());
        }

        st.pop();

        while(temp.size() > 0){
            st.push(temp.pop());
        }
        return st;
    } 

    //displaying the elments of the stack without using inbuild method....
    public static void display(Stack<Integer> st){
        int[] arr = new int[st.size()];
        int i = 0;
        while(st.size()>0){
            arr[i] = st.pop();
            i++;
        }
        
        while(i>0){
            st.push(arr[i-1]);
            System.out.println(arr[i-1]);
            i--;
        }
    }

    //displaying reversed stack recursively....
    public static void displayReversedStackRec(Stack<Integer> st){
        if(st.size() == 0){
            return;
        }
        int top = st.pop();
        System.out.println(top);
        displayReversedStackRec(st);
        st.push(top);
    }


    //displaying stack recursively....
    public static void displayStackRec(Stack<Integer> st){
        if(st.size() == 0){
            return;
        }
        int top = st.pop();
        displayStackRec(st);
        System.out.println(top);
        st.push(top);
    }

    //push at base using recursion....
    public static void pushAtBase(Stack<Integer> st , int ele){
        if(st.size() == 0){
            st.push(ele);
            return;
        }
        int x = st.pop();
        pushAtBase(st, ele);
        st.push(x);
    }

    //reverse the stack recursivly....
    public static void reverse(Stack<Integer> st){
        if(st.size() == 1){
            return;
        }
        int ele = st.pop();
        reverse(st);
        pushAtBase(st, ele);

    }


    // remove element using recursion when index of the element is given....
    public static void remove(Stack<Integer> st, int idx){
        if(st.size() == idx+1){
            st.pop();
            return;
        }
        int ele = st.pop();
        remove(st, idx);
        st.push(ele);
    } 

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(12);
        st.push(10);
        st.push(8);
        st.push(9);
        st.push(11);


    // // Making a metod to insert an element in stack at a given index....

        // System.out.println("Stack before inserting the element: ");
        // System.out.println(st);

        // insert(st, 100, 5);

        // System.out.println("Stack after inserting the element: ");
        // System.out.println(st);





    // //deleting an element from the Stack at a given index....

        // System.out.println("Stack before deleting the element: ");
        // System.out.println(st);

        // delete(st, 5);

        // System.out.println("Stack after deleting the element: ");
        // System.out.println(st);




    // //displaying the elments of the stack without using inbuild method....
        // System.out.println(st);
        // display(st);
        // System.out.println(st);

        // displayReversedStackRec(st);
        // System.out.println(st);

        // displayStackRec(st);





    // //push at base using recursion
    //     System.out.println(st);
    //     pushAtBase(st, 200);
    //     System.out.println(st);




    // //reverse the stack recursivly....
    //     System.out.println(st);
    //     reverse(st);
    //     System.out.println(st);
    



    // //remove an element from a stack of a given index using recursion.... 
    //     remove(st, 4);
    //     System.out.println(st);

        

    }
}






















































