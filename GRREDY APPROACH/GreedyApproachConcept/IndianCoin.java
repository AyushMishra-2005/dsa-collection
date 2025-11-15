package GreedyApproachConcept;
import java.util.*;
public class IndianCoin {
    public static void main(String[] args) {
        Integer[] arr = {1,2,5,10,20,50,100,500,2000};
        ArrayList<Integer> list = new ArrayList<>();

        // Lamda function to reverse a array using Comparator
        Arrays.sort(arr , Comparator.reverseOrder());

        int amount = 5351;
        for(int i = 0; i<arr.length; i++){
            if(arr[i] <= amount){
                int x = amount / arr[i];
                for(int j = 0; j<x; j++){
                    list.add(arr[i]);
                }

                amount = amount % arr[i];
            }
        }
        System.out.println("Total notes required is: "+list.size());
        System.out.println(list);
    }
}









































