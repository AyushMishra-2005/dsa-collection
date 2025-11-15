/* Write an efficient algorithm that searches for a value target in an
m x n integer matrix matrix. Leet code - 240*/

public class ques8 {
    public static void find(int[][] arr, int target){
        int n = arr.length;
        int m = arr[0].length - 1;
        int i = 0;
        while(i<n && m>=0){
            System.out.println(arr[i][m]);
            if(arr[i][m] == target){
                System.out.println(true);
                break;
            }
            else if(arr[i][m]<target){
                i++;
            }
            else if(arr[i][m]>target){
                m--;
            }
        }
    }
    public static void main(String[] args) {
       int[][] arr = {{2,4,6,8},{5,6,7,20},{7,11,13,25},{12,14,17,30}};
       find(arr, 21);
    }
}






































