/* Finding the given target in a two dimentional array. Leet Code - 74 */

public class ques7 {
    public static void find(int[][] arr, int target){
        int n = arr.length;
        int m = arr[n-1].length;
        int st = 0;
        int end = n*m-1;
        int ans = -1;

        while(st<=end){
            int mid = st+((end-st)/2);
            if(arr[mid/m][mid%m] == target){
                ans = mid;
                break;
            }else if(arr[mid/m][mid%m]<target){
                st = mid + 1;
            }else if(arr[mid/m][mid%m]>target){
                end = mid - 1;
            }
        }
        System.out.println(ans);
    }
    public static void main(String[] args) {
        int[][] arr = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        find(arr, 60);
    }
}





























