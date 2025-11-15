/* Evaluation of infix expression for - , * , / , +  */

// package STACKS;
// import java.util.Stack;
// class InfixExpression{
//     String st;
//     public InfixExpression(String st){
//         this.st = st;
//     }
//     Stack<Integer> num = new Stack<>();
//     Stack<Character> ch = new Stack<>();

//     public int get_infix_operation(){
//         for(int i = 0; i<st.length(); i++){
//             char x = st.charAt(i);
//             int ascii = (int)x;
//             if(ascii>=48 && ascii<=57){
//                 num.push(ascii-48);
//             }
//             else if(ch.size() == 0){
//                 ch.push(x);
//             }
//             else if(ch.size()!= 0){
//                 if((x == '+' || x == '-') || ((x == '*' || x == '/') && (ch.peek() == '*' || ch.peek() == '/'))){
//                     char temp = ch.pop();
//                     int v2 = num.pop();
//                     int v1 = num.pop();
//                     num.push(operation(v1, temp, v2));
//                     ch.push(x);
//                 }
//                 else{
//                     ch.push(x);
//                 }
//             }
//         }
//         while(num.size()>1){
//             char temp = ch.pop();
//             int v2 = num.pop();
//             int v1 = num.pop();
//             num.push(operation(v1, temp, v2));
//         }
//         return num.peek();
//     }
//     private int operation(int val1, char operator, int val2){
//         switch(operator){
//             case '*':
//                 return val1*val2;
//             case '/':
//                 return val1/val2;
//             case '+':
//                 return val1+val2;
//             case '-':
//                 return val1-val2;
//             default: 
//                 return 0;
//         }
//     }
// }
// public class ques13 {
//     public static void main(String[] args) {
//         String st = "9-5+3*4/6";
//         InfixExpression obj = new InfixExpression(st);
//         System.out.println(obj.get_infix_operation());

//     }
// }














/* Evaluation of infix expression for - , * , / , ) , ( , +  */



package STACKS;
import java.util.Stack;
class InfixExpression{
    String st;
    public InfixExpression(String st){
        this.st = st;
    }
    Stack<Integer> num = new Stack<>();
    Stack<Character> ch = new Stack<>();

    public int get_infix_operation(){
        for(int i = 0; i<st.length(); i++){
            char x = st.charAt(i);
            int ascii = (int)x;
            if(ascii>=48 && ascii<=57){
                num.push(ascii-48);
            }
            else if(ch.size() == 0 || x == '(' || ch.peek() == '('){
                ch.push(x);
            }
            else{
                if(x == ')'){
                    while(ch.peek() != '('){ 
                        char temp = ch.pop();
                        int v2 = num.pop();
                        int v1 = num.pop();
                        num.push(operation(v1, temp, v2));
                    }
                    ch.pop();
                }
                else if((x == '+' || x == '-') || ((x == '*' || x == '/') && (ch.peek() == '*' || ch.peek() == '/'))){
                    char temp = ch.pop();
                    int v2 = num.pop();
                    int v1 = num.pop();
                    num.push(operation(v1, temp, v2));
                    ch.push(x);
                }
                else{
                    ch.push(x);
                }
            }
            System.out.println(ch);
        }
        System.out.println(ch);
        System.out.println(num);
        while(num.size()>1){
            char temp = ch.pop();
            int v2 = num.pop();
            int v1 = num.pop();
            num.push(operation(v1, temp, v2));
        }
        return num.peek();
    }
    private int operation(int val1, char operator, int val2){
        switch(operator){
            case '*':
                return val1*val2;
            case '/':
                return val1/val2;
            case '+':
                return val1+val2;
            case '-':
                return val1-val2;
            default: 
                return 0;
        }
    }
}
public class ques13 {
    public static void main(String[] args) {
        String st = "9-(5+3)*4/6";
        InfixExpression obj = new InfixExpression(st);
        System.out.println(obj.get_infix_operation());

    }
}















































