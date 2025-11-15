package GreedyApproachConcept;
import java.util.*;
public class FractionalKnapsack {
    public static void main(String[] args) {
        int[] weight = {10,20,30};
        int[] value = {60,100,120};

        double[][] arr = new double[weight.length][2];
        for(int i = 0; i<weight.length; i++){
            arr[i][0] = i;
            arr[i][1] = (double)value[i]/weight[i]; 
        }

        // Lamda function
        Arrays.sort(arr, Comparator.comparingDouble(o -> o[1]));

        int size = 50;
        int remain = size;
        int totalVal = 0;
        for(int i = 0; i<weight.length; i++){
            if(remain == 0){
                break;
            }

            int idx = weight.length - 1 - i;
            
            if(remain >= weight[(int) arr[idx][0]]){
                remain -= weight[(int) arr[idx][0]];
                totalVal += value[(int) arr[idx][0]];
            }else{
                int temp = (int)arr[idx][1] * remain;
                totalVal += temp;
            }
        }

        System.out.println(totalVal);
    }
}










































