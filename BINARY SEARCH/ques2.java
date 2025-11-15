/* Last occurrance of an element in an given array */

public class ques2 {
    public static void search(int[] arr , int target){
        int size = arr.length-1;
        int mid = size/2;
        int st = 0; 
        int end = arr.length-1;
        int val = -1;
        while(st<=end){
            mid = (st+end)/2;
            System.out.println(arr[mid]);
            if(arr[mid] == target){
                st = mid+1;
                val = mid;
            }
            else if(arr[mid] > target){
                end = mid-1;
            }
            else if(arr[mid]<target){
                st = mid+1;
            }   
        }
        System.out.println(val);
    }
    public static void main(String[] args) {
        int[] arr = {5,5,5,6,6,7,7,7,8};
        search(arr, 7);
    }
}
