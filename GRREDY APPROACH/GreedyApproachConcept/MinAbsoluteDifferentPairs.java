package GreedyApproachConcept;
import java.util.*;
public class MinAbsoluteDifferentPairs {
    public static void main(String[] args) {
        int[] a = {4,1,8,7};
        int[] b = {2,3,6,5};
        Arrays.sort(a);
        Arrays.sort(b);
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        int sum = 0;
        for(int i = 0; i<a.length; i++){
            sum += Math.abs(a[i] - b[i]);
            ArrayList<Integer> temp = new ArrayList<>();    
            temp.add(a[i]);
            temp.add(b[i]);
            list.add(temp);
        }

        System.out.println("Min absolute difference if : "+sum);
        System.out.println(list);

    }
}
                         







































