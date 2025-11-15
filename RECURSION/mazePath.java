/* Calculate the total number of ways to reach a target in a given maze */

public class mazePath {

    private static int totalPath(int sr, int sc, int er, int ec){
        if(sr > er || sc > ec){
            return 0;
        }
        if(sr == er && sc == ec){
            return 1;
        }
        int downWays = totalPath(sr+1, sc, er, ec);
        int rightWays = totalPath(sr, sc+1, er, ec);
        int total = downWays + rightWays;
        return total;
    }

    public static void main(String[] args) {
        int rows = 3;
        int cols = 3;
        int count = totalPath(1,1,rows,cols);
        System.out.println(count);
    }
}
















































