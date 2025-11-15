package Practice;
import java.util.*;
public class Practice8 {
  public static int binarySearch(int[] arr, int st, int end, int target){
    if(st > end){
      return -1;
    }
    int mid = (st + end) / 2;

    if(arr[mid] ==  target){
      return mid;
    }else if(arr[mid] > target){
      return binarySearch(arr, st, mid-1, target);
    }else{
      return binarySearch(arr, mid+1, end, target);
    }
  }
  public static void main(String[] args) {
    int[] arr = {2, 4, 2, 32, 53, 23, 5, 2};
    Arrays.sort(arr);
    System.out.println(Arrays.toString(arr));
    System.out.println(binarySearch(arr, 0, arr.length-1, 32));
  }
}
