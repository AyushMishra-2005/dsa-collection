/* converting infix expression to prefix expression */


package STACKS;
import java.util.Stack;
class PrefixExpression{
    String st;
    Stack<String> num = new Stack<>();
    Stack<Character> ch = new Stack<>();
    public PrefixExpression(String st){
        this.st = st;
    }
    
    public void find_prefix_expresson(){
        for(int i = 0; i<st.length(); i++){
            char x = st.charAt(i);
            int ascii = (int) x;
            if(ascii >= 48 && ascii <= 57){
                String l = ""+x;
                num.push(l);
            }
            else if(ch.size() == 0 || x == '(' || ch.peek() == '('){
                ch.push(x);
            }
            else{
                if(x == ')'){
                    while(ch.peek() != '('){
                        char temp = ch.pop();
                        String v2 = num.pop();
                        String v1 = num.pop();
                        String fin = ""+temp+v1+v2;
                        num.push(fin);
                    }
                    ch.pop();
                }
                else if(x == '+' || x == '-'){
                    char temp = ch.pop();
                    String v2 = num.pop();
                    String v1 = num.pop();
                    String fin = ""+temp+v1+v2;
                    num.push(fin);
                    ch.push(x);
                }
                else if((x == '*' || x == '/') && (ch.peek() == '*' || ch.peek() == '/') ){
                    char temp = ch.pop();
                    String v2 = num.pop();
                    String v1 = num.pop();
                    String fin = ""+temp+v1+v2;
                    num.push(fin);
                    ch.push(x);
                }
                else{
                    ch.push(x);
                }
            }
        }
        while(num.size()>1){
            char temp = ch.pop();
            String v2 = num.pop();
            String v1 = num.pop();
            String fin = ""+temp+v1+v2;
            num.push(fin);
        }
        System.out.println(num.peek());
    }
}
public class ques14 {
    public static void main(String[] args) {
        String x = "(9-(((5+3)*4)/6))";
        PrefixExpression obj = new PrefixExpression(x);
        obj.find_prefix_expresson();
    }
}












// /* converting infix expression to postfix expression */


// package STACKS;
// import java.util.Stack;
// class PrefixExpression{
//     String st;
//     Stack<String> num = new Stack<>();
//     Stack<Character> ch = new Stack<>();
//     public PrefixExpression(String st){
//         this.st = st;
//     }
    
//     public void find_prefix_expresson(){
//         for(int i = 0; i<st.length(); i++){
//             char x = st.charAt(i);
//             int ascii = (int) x;
//             if(ascii >= 48 && ascii <= 57){
//                 String l = ""+x;
//                 num.push(l);
//             }
//             else if(ch.size() == 0 || x == '(' || ch.peek() == '('){
//                 ch.push(x);
//             }
//             else{
//                 if(x == ')'){
//                     while(ch.peek() != '('){
//                         char temp = ch.pop();
//                         String v2 = num.pop();
//                         String v1 = num.pop();
//                         String fin = ""+v1+v2+temp;
//                         num.push(fin);
//                     }
//                     ch.pop();
//                 }
//                 else if(x == '+' || x == '-'){
//                     char temp = ch.pop();
//                     String v2 = num.pop();
//                     String v1 = num.pop();
//                     String fin = ""+v1+v2+temp;
//                     num.push(fin);
//                     ch.push(x);
//                 }
//                 else if((x == '*' || x == '/') && (ch.peek() == '*' || ch.peek() == '/') ){
//                     char temp = ch.pop();
//                     String v2 = num.pop();
//                     String v1 = num.pop();
//                     String fin = ""+v1+v2+temp;
//                     num.push(fin);
//                     ch.push(x);
//                 }
//                 else{
//                     ch.push(x);
//                 }
//             }
//         }
//         while(num.size()>1){
//             char temp = ch.pop();
//             String v2 = num.pop();
//             String v1 = num.pop();
//             String fin = ""+v1+v2+temp;
//             num.push(fin);
//         }
//         System.out.println(num.peek());
//     }


// }
// public class ques14 {
//     public static void main(String[] args) {
//         String x = "9-(5+3)*4/6";
//         PrefixExpression obj = new PrefixExpression(x);
//         obj.find_prefix_expresson();
//     }
// }



































































