/* Calculate the maximum length for making the rope */
import java.util.*;
public class ConnectN_Ropes {
    public static void main(String[] args) {
        int[] ropes = {3,4,2,3,6};
        PriorityQueue<Integer> qu = new PriorityQueue<>();
        for(int i = 0; i<ropes.length; i++){
            qu.add(ropes[i]);
        }
        int cost = 0;
        while(qu.size() > 1){
            int a = qu.remove();
            int b = qu.remove();
            cost+= (a+b);
            qu.add(a+b);
        }
        System.out.println("The maximum cost for making the rope is: "+cost);
    }
}












































