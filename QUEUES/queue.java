// import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
public class queue{
    public static void main(String[] args) {
        Queue<Integer> qu = new LinkedList<>();
        // Queue<Integer> qu1 = new ArrayDeque<>();
        qu.add(1);
        qu.add(2);
        qu.add(3);
        qu.add(4);
        qu.add(5);
        System.out.println(qu);

        qu.remove();
        System.err.println(qu);

        qu.poll();
        System.out.println(qu);

        System.out.println(qu.size());

        System.out.println(qu.element());
        System.out.println(qu.peek());

        for(Integer x : qu){
            System.out.println(x);
        }

        
    }
}
































































