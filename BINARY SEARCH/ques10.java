/* Find the peek of the element of a given array */

public class ques10 {
    public static void find(int[] arr){
        int st = 0; 
        int end = arr.length - 1;
        while(st<=end){
            int mid = (st + end)/2;
            if((mid == 0 || arr[mid]>arr[mid-1]) && (mid == arr.length-1 || arr[mid]>arr[mid+1]) ){
                System.out.println(arr[mid]);
                break;
            }
            if(arr[mid]<arr[mid+1]){
                st = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,1,3,5,6,4};
        find(arr);
    }
}































