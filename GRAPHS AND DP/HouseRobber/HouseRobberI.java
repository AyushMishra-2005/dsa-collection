package HouseRobber;

import java.util.Arrays;

public class HouseRobberI {
  public static int helper(int[] a) {
    int n = a.length;
    int prev = a[0];
    int prev_prev = 0;
    for (int i = 1; i < n; i++) {
      int pick = a[i];
      if (i > 1) {
        pick += prev_prev;
      }

      int not_pick = 0 + prev;

      int max = Math.max(pick, not_pick);

      prev_prev = prev;
      prev = max;

    }
    return prev;
  }

  public static void main(String[] args) {
    int[] a = {2, 5, 8, 9, 1};
    int n = a.length;
    if (n == 1){
      System.out.println(a[0]);
      return;
    }

    int ans1 = helper(Arrays.copyOfRange(a, 1, n));
    int ans2 = helper(Arrays.copyOfRange(a, 0, n - 1));
    System.out.println(Math.max(ans1, ans2));
  }
}
