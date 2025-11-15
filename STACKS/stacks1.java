// TAKING INPUT OF THE STACK AND COPYING THE STACK ELEMENTS TO ANOTHER STACK..........

package STACKS;

import java.util.Stack;
import java.util.Scanner;

public class stacks1 {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        System.out.println("enter the number of elements of the stack: ");
        int x = sc.nextInt();
        System.out.println("enter the elements: ");
        for(int i = 0; i<x; i++){
            int ele = sc.nextInt();
            st.push(ele);
        }
        System.out.println("displaying the stack: ");
        System.out.println(st);

        Stack<Integer> temp = new Stack<>();
        while(st.size()>0){
            int ele = st.pop();
            temp.push(ele);
        }
        System.out.println(temp);

        Stack<Integer> copy = new Stack<>();
        while(temp.size()>0){
            int ele = temp.pop();
            copy.push(ele);
        }
        System.out.println("copyed stack is: ");
        System.out.println(copy);

    }
}
























































