import java.util.*;
public class ArrayPermutation2 {
    public static void permutation(List<List<Integer>> list, int idx, int[] arr){
        if(idx == arr.length-1){
            List<Integer> ans = new ArrayList<>();
            for(var x : arr){
                ans.add(x);
            }
            list.add(ans);
            return;
        }
        for(int i = idx; i<arr.length; i++){
            swap(arr, idx, i);
            permutation(list, idx+1, arr);
            swap(arr, idx, i);
        }
    }
    private static void swap(int[] arr, int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
    public static void main(String[] args) {
        List<List<Integer>> list = new ArrayList<>();
        int[] arr = {1,2,3};
        permutation(list, 0, arr);
        System.out.println(list);
    }
}




































