/* Conversion of Postfix Expression to infix Expression */
package STACKS;
import java.util.Stack;
public class ques19 {
    public static void PostfixToInfix(String st){
        Stack<String> num = new Stack<>();
        for(int i = 0; i<st.length(); i++){
            char ch = st.charAt(i);
            int ascii = (int)ch;
            if(ascii >= 48 && ascii <= 57){
                num.push(""+ch);
            }else{
                String v2 = num.pop();
                String v1 = num.pop();
                String temp = "("+v1+ch+v2+")";
                num.push(temp);
            }
        }
        System.out.println(num.peek());
    }
    public static void main(String[] args) {
        PostfixToInfix("6435+*/9-");
    }
}






















































