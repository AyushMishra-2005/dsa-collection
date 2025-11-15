/* Find minimum element of a rotated sorted array */

public class ques4 {
    public static void findMin(int[] arr){
        int st = 0;
        int end = arr.length - 1;
        int ans = -1;
        while(st<=end){
            int mid = (st+end)/2;
            if(arr[mid]>arr[arr.length-1]){
                st = mid+1;
            }
            else if(arr[mid]<=arr[arr.length-1]){
                ans = mid;
                end = mid-1;
            }
        }
        System.out.println(ans);
    }
    public static void main(String[] args) {
        int[] arr = {3,4,5,1,2};
        findMin(arr);
    }
}










































