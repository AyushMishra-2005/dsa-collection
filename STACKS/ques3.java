// check whether a given bracket sequence "for example :- (()(()()))(" is balanced of not.....


package STACKS;
import java.util.Scanner;
import java.util.Stack;


public class ques3 {

    public static boolean isBalanced(String x){
        Stack<Character> st = new Stack<>();
        for(int i = 0; i<x.length(); i++){
            System.out.println("*");
            char ch = x.charAt(i);
            if(ch == '('){
                st.push(ch);
            }
            if(ch == ')'){
                if(st.size()==0){
                    return false;
                }
                st.pop();
            }
            if(x.charAt(x.length()-1) == '('){
                return false;
            }
        }
        if(st.size() == 0){
            return true;
        }else{
            return false;
        }
    }


//find how many brackets we need to remove to correct the bracket sequence....
    public static int removeBracket(String x){
        Stack<Character> st = new Stack<>();
        for(int i = 0; i<x.length(); i++){
            System.out.println("*");
            char ch = x.charAt(i);
            if(ch == '('){
                st.push(ch);
            }
            
            if(ch == ')'){
                if(st.size()==0|| st.peek()!='('){
                    st.push(ch);
                    continue;
                }
                st.pop();
            }
        }
        if(st.size() == 0){
            System.out.println("Equation is Balanced.");
            return 0;
        }else{
            return st.size();
        }
    }

    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        String x = sc.nextLine();
        System.out.println(isBalanced(x));
        System.out.println(removeBracket(x));

    }
}




















































