/* Binary search algorithm by Iteration Method */

public class BinarySearchByIteration {
    public static boolean search(int[] arr , int target){
        boolean bol = false;
        int size = arr.length-1;
        int mid = size/2;
        int st = 0; 
        int end = arr.length-1;
        while(st<=end){
            System.out.println(mid);
            System.out.println("*");
            if(arr[mid] == target){
                bol = true;
                return bol;
            }
            else if(arr[mid] > target){
                end = mid-1;
                mid = (st+end)/2;
            }
            else if(arr[mid]<target){
                st = mid+1;
                mid = (st+end)/2;
            }   
        }
        return bol;
    }
    public static void main(String[] args) {
        int[] arr = {5,5,5,6,6,7,7,7,8};
        System.out.println(search(arr, 7));
    }
}














































