/* Evaluation of postFix Expression */

package STACKS;
import java.util.Stack;
public class ques15 {
    public static void calculate_PostfixExpression(String st){
        Stack<Integer> num = new Stack<>();
        for(int i = 0; i<st.length(); i++){
            char x = st.charAt(i);
            int ascii = (int)x;
            if(ascii>=48 && ascii<=57){
                num.push(ascii - 48);
            }
            else{
                int v2 = num.pop();
                int v1 = num.pop();
                int finalVal = 0;
                if(x == '+'){
                    finalVal = v1 + v2;
                }
                else if(x == '-'){
                    finalVal = v1 - v2;
                }
                else if(x == '/'){
                    finalVal = v1 / v2;
                }
                else if(x == '*'){
                    finalVal = v1 * v2;
                }
                num.push(finalVal);
            }
        }
        System.out.println(num.peek());
    }
    public static void main(String[] args) {
        String x = "953+4*6/-";
        calculate_PostfixExpression(x);
    }
}

















































