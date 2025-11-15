// check whether a given bracket sequence "for example :- [{()}{{}}]" is balanced of not.....




package STACKS;

import java.util.Stack;
import java.util.Scanner;

public class ques4 {
    public static boolean validity(String x){
        Stack<Character> st = new Stack<>();
        for(int i = 0; i<x.length(); i++){
            char ch = x.charAt(i);
            if(ch == '(' || ch == '{' || ch == '['){
                st.push(ch);
            }
            if(ch == ')' || ch == '}' || ch == ']'){
                if(st.size() == 0){
                    return false;
                }
                if(ch == ')' & st.peek() != '('){
                    return false;
                }
                if(ch == '}' & st.peek() != '{'){
                    return false;
                }if(ch == ']' & st.peek() != '['){
                    return false;
                }
                st.pop();
            }
        }
        if(st.size() != 0){
            return false;
        }else{
            return true;
        }
    }
    
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        String x = sc.nextLine();
        System.out.println(validity(x));
    }
}


























































