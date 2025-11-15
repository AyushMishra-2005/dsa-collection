/* BinarySearch algorithm by Recursion */
public class BinarySearchByRecursion {
    public static boolean search(int[] arr , int target, int st, int end){
        if(st>end){
            return false;
        }
        int mid = (st+end)/2;
        if(arr[mid] == target){
            return true;
        }
        else if(arr[mid]>target){
            return search(arr, target, st, mid-1);
        }
        else{
            return search(arr, target, mid+1, end);
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,22,32};
        System.out.println(search(arr, 22, 0, arr.length-1));
    }
}
















































