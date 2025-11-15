/* Conversion of a PostFix expression to a Prefix Expression */

package STACKS;
import java.util.Stack;
public class ques18 {
    public static void PostfixToPrefix(String st){
        Stack<String> num = new Stack<>();
        for(int i = 0; i<st.length(); i++){
            char ch = st.charAt(i);
            int ascii = (int)ch;
            if(ascii >= 48 && ascii <= 57){
                num.push(""+ch);
            }
            else{
                String v2 = num.pop();
                String v1 = num.pop();
                String temp = ""+ch+v1+v2;
                num.push(temp);
            }
        }
        System.out.println(num.peek());
    }
    public static void main(String[] args) {
        String x = "953+4*6/-";
        PostfixToPrefix(x);
    }
}


















































