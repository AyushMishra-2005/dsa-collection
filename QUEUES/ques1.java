import java.util.LinkedList;
import java.util.Queue;
public class ques1 {
    public static void printQueue(Queue<Integer> q){
        Queue<Integer> temp = new LinkedList<>();
        while(q.size()>0){
            System.out.println(q.peek());
            temp.add(q.poll());
        }
        while(temp.size() > 0){
            q.add(temp.poll());
        }
        System.out.println(q);
    }
    public static void printRecursively(Queue<Integer> q){
        if(q.size() == 0){
            return;
        }
        int top = q.remove();
        System.out.println(top);
        printRecursively(q);
        q.add(top);
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        printQueue(q);
        printRecursively(q);
    }
}

























































