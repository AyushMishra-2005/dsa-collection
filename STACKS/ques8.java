// package STACKS;
// class myStack<t>{
//         private Object[] arr = new Object[5];
//         private int size = 0;
        
//         public void push(t element){
//             if(isFull()){
//                 System.out.println("Your stack is full.");
//                 return;
//             }
//             arr[size] = element;
//             size++;
//         }
//         public t peek(){
//             if(isEmpty()){
//                 System.out.println("Stack is empty.");
//                 return null;
//             }
//             return (t)arr[size-1];
//         }
//         public t pop(){
//             if(isEmpty()){
//                 System.out.println("Stack is empty.");
//                 return null;
//             }
//             Object[] arrCopy = new Object[5];
//             int i = 0;
//             Object del = null;
//             for(Object ele : arr){
//                 if(i == size-1){
//                     del = ele;
//                     break;
//                 }
//                 arrCopy[i] = ele;
//                 i++;
//             }
//             arr = arrCopy;
//             size--;
//             return (t)del;
//         }
//         public int size(){
//             return size;
//         }
//         public boolean isEmpty(){
//             if(size == 0){
//                 return true;
//             }
//             return false;
//         }
//         public boolean isFull(){
//             if(size == arr.length){
//                 return true;
//             }
//             return  false;
//         }
//         public void display(){
//             int i = 0;
//             for(Object ele : arr){
//                 if(i == size){
//                     break;
//                 }
//                 System.out.println(ele);
//                 i++;
//             }
//         }
    
//     }
//     public class ques8{
//         public static void main(String[] args) {
//             myStack<String> str = new myStack<>();
//             str.push("Ayush");
//             str.push("Pratyush");
//             str.push("Kundan");
//             str.display();
//             System.out.println(str.peek());
//             System.out.println(str.pop());
//             str.display();
//             str.push("Hetvi");
//             str.pop();
//             str.display();
    
//         }
//     }
    



















































