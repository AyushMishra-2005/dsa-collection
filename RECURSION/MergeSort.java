/* Implementation of Merge Sort using recursion */


/* Method 1 */
import java.util.Arrays;
public class MergeSort {
    static int[] mergeSort(int[] arr){
        if(arr.length == 1){
            return arr;
        }

        int mid = arr.length/2;
        int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(arr, mid,arr.length));

        System.out.println("left : "+Arrays.toString(left));
        System.out.println("right : "+Arrays.toString(right));
        
        int[] ans = merge(left , right);
        System.out.println("ans : "+Arrays.toString(ans));
        System.out.println();
        return  ans;

    }
    private static int[] merge(int[] left, int[] right){
        
        int[] mix = new int[left.length+right.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while(i<left.length && j<right.length){
            if(left[i]<right[j]){
                mix[k] = left[i];
                i++;
            }else{
                mix[k] = right[j];
                j++;
            }
            k++;
        }
        if(i == left.length && j<right.length){
            while(j<right.length){
                mix[k] = right[j];
                j++;
                k++;
            }
        }
        else if(j == right.length && i<left.length){
            while(i<left.length){
                mix[k] = left[i];
                i++;
                k++;
            }
        }
        return mix;
    }
    public static void main(String[] args) {
        int[] arr = {12,3,1,4,5,0,11,10,9};
        arr = mergeSort(arr);

        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
        
    }
}














/* Method 2 */
// import java.util.Arrays;
// public class MergeSort {
//     static void mergeSort(int[] arr, int st , int end){
//         if(arr.length == 0){
//             return;
//         }
//         if(end - st == 1){
//             return;
//         }
//         int mid = st + (end - st)/2;
//         mergeSort(arr, st, mid);
//         mergeSort(arr, mid, end);

//         merge(arr, st, mid, end);
//     }
//     private static void merge(int[] arr, int st, int mid, int end){
//         int[] ans = new int[end-st];
//         int i = st;
//         int j = mid;
//         int k = 0;
//         while(i<mid && j<end){
//             if(arr[i]<arr[j]){
//                 ans[k] = arr[i];
//                 i++;
//             }else{
//                 ans[k] = arr[j];
//                 j++;
//             }
//             k++;
//         }
//         while(i<mid){
//             ans[k] = arr[i];
//             i++; 
//             k++;
//         }
//         while(j<end){
//             ans[k] = arr[j];
//             j++;
//             k++;
//         }
       
//         for(int l = 0 ; l<ans.length; l++){
//             arr[st+l] = ans[l];
//         }
//     }
//     public static void main(String[] args) {
//         int[] arr = {12,3,1,4,5,0,11};
         
//         mergeSort(arr, 0, arr.length);
//         System.out.println(Arrays.toString(arr));
        
//     }
// }




























