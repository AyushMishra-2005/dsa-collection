package MatrixMultiplication;

public class MatrixMultiplication2 {
  public static void printParenthesis(int[][] split, int i, int j){
    if(i == j){
      System.out.print("A"+i);
    }else{
      System.out.print("(");
      printParenthesis(split, i, split[i][j]);
      printParenthesis(split, split[i][j]+1, j);
      System.out.print(")");
    }
  }
  public static int helper(int[] arr){
    int size = arr.length;
    int[][] dp = new int[size][size];
    int[][] split = new int[size][size];
    for(int i = 0; i<size; i++){
      dp[i][i] = 0;
    }

    for(int len = 2; len < size; len++){
      for(int i = 1; i<size-len+1; i++){
        int j = len+i-1;
        dp[i][j] = Integer.MAX_VALUE;
        for(int k = i; k < j; k++){
          int cost = dp[i][k] + dp[k+1][j] + arr[i-1]*arr[k]*arr[j];
          if(dp[i][j] > cost){
            dp[i][j] = cost;
            split[i][j] = k;
          }
        }
      }
    }

    for(int i = 0; i<size; i++){
      for(int j = 0; j<size; j++){
        System.out.print(split[i][j]+" ");
      }
      System.out.println();
    }

    printParenthesis(split, 1, size-1);
    System.out.println();

    return dp[1][size-1];
  }
  public static void main(String[] args) {
    int[] arr = {5, 4, 6, 2, 7};
    System.out.println(helper(arr));
  }  
}
