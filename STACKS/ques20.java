/* Convert Prefix Expression to Infix Expression */

package STACKS;
import java.util.Stack;
public class ques20 {
    public static void PrefixToInfix(String st){
        Stack<String> num = new Stack<>();
        for(int i = st.length() - 1; i>=0; i--){
            char x = st.charAt(i);
            int ascii = (int)x;
            if(ascii >= 48 && ascii <= 57){
                num.push(""+x);
            }
            else{
                String v2 = num.pop();
                String v1 = num.pop();
                num.push("("+v2+x+v1+")");
            }
        }       
        System.out.println(num.peek());
    }
    public static void main(String[] args) {
        PrefixToInfix("-9/*+5346");
    }
}





















































