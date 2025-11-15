/* Conversion of a Prefix Expression to a Postfix Expression */

package STACKS;
import java.util.Stack;
public class ques17 {
    public static void PrefixToPostfix(String st){
        Stack<String> num = new Stack<>();
        for(int i = st.length()-1; i>=0; i--){
            char ch = st.charAt(i);
            int ascii = (int)ch;
            if(ascii >= 48 && ascii <= 57){
                num.push(""+ch);
            }
            else{
                String v2 = num.pop();
                String v1 = num.pop();
                String temp = v2+v1+ch;
                num.push(temp);
            }
        }
        System.out.println(num.peek());
    }
    public static void main(String[] args) {
        String x = "-9/*+5346";
        PrefixToPostfix(x);
    }
}


























































