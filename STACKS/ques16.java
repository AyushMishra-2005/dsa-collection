/* Evaluation of preFix Expression */

package STACKS;
import java.util.Stack;
public class ques16 {
    public static void evaluatePrefixExpression(String st){
        Stack<Integer> num = new Stack<>();
        for(int i = st.length()-1 ; i>=0; i--){
            char ch = st.charAt(i);
            int ascii = (int)ch;
            if(ascii>=48 && ascii<=57){
                num.push(ascii - 48);
            }
            else{
                int v1 = num.pop();
                int v2 = num.pop();
                int finalVal = 0;
                if(ch == '+'){
                    finalVal = v1 + v2;
                }
                else if(ch == '-'){
                    finalVal = v1 - v2;
                }
                else if(ch == '/'){
                    finalVal = v1 / v2;
                }
                else if(ch == '*'){
                    finalVal = v1 * v2;
                }
                num.push(finalVal);
            }
        }
        System.out.println(num.peek());
    }
    public static void main(String[] args) {
        String x = "-9/*+5346";
        evaluatePrefixExpression(x);
    }
}































































