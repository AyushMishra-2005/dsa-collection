package GreedyApproachConcept;
import java.util.*;
public class MaxLengthChainOfPairs {
    public static void main(String[] args) {
        int[][] pairs = {{5,24},{39,60},{5,28},{27,40},{50,90}};

        //Lamda function
        Arrays.sort(pairs, Comparator.comparingDouble(o -> o[1]));

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();
        temp.add(pairs[0][0]); 
        temp.add(pairs[0][1]); 
        list.add(temp);

        int size = 1;
        int lastEnd = pairs[0][1];

        for(int i = 1; i<pairs.length; i++){
            if(pairs[i][0] > lastEnd){
                size++;
                lastEnd = pairs[i][1];

                ArrayList<Integer> t = new ArrayList<>();
                t.add(pairs[i][0]);
                t.add(pairs[i][1]);

                list.add(t);
            }
        }

        System.out.println("The size is : "+size);
        System.out.println(list);

    }
}






















































