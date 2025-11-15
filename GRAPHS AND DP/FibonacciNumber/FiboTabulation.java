package FibonacciNumber;

public class FiboTabulation {
  public static int fiboTabu(int n){
    int[] dp = new int[n+1];
    dp[0] = 0;
    dp[1] = 1;

    for(int i = 2; i<=n; i++){
      dp[i] = dp[i-1] + dp[i-2];
    }
    return dp[n];
  }

  public static int fiboTabu2(int n){
    int prev = 0;
    int prev_prev = 1;

    for(int i = 2; i<=n; i++){
      int curr = prev + prev_prev;
      prev_prev = prev;
      prev = curr;
    }

    return prev+prev_prev;
  }

  public static void main(String[] args) {
    System.out.println(fiboTabu(5));
    System.out.println(fiboTabu2(5));
  }
}
