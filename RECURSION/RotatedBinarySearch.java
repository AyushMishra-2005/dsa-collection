/* Search for an element on a Rotated sorted array Recursively */
public class RotatedBinarySearch {
    static int findElement(int[] arr, int st, int end, int target){
        if(st>end){
            return -1;
        }
        int mid = st + (end - st)/2;
        if(target == arr[mid]){
            return mid;
        }
        else if(arr[mid]<arr[end]){
            if(target>=arr[mid] && target<=arr[end]){
                return findElement(arr, mid+1, end, target);
            }else{
                return findElement(arr, st, mid-1, target);
            }
        }else if (arr[mid] >= arr[end]){
            if(target>=arr[st] && target<=arr[mid]){
                return findElement(arr, st, mid-1, target);
            }else{
                return findElement(arr, mid+1, end, target);
            }
        }
        
        return -1;
       
    }
    public static void main(String[] args) {
        int[] arr = {5,6,7,8,1,2,3,4};
        System.out.println(findElement(arr, 0, arr.length-1,8));
    }
}














































