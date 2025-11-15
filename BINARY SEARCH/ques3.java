/* Find the square root of the given number using Binary Search method */

public class ques3 {
    public static void squareRoot(int target){
        int st = 0;
        int end = target;
        
        int ans = -1;
        while(st <= end){
            int mid = st + (end - st)/2;
            int val = mid*mid;
            if(val == target){
                ans = mid;
                break;
            }
            else if(val > target){
                end = mid-1;
            }
            else{
                st = mid + 1;
                ans = mid;
            }
        }
        System.out.println(ans);
    }
    public static void main(String[] args) {
        squareRoot(24);
    }
}






































