public class practice {
    public static void ratInMaze(int sr, int sc, int er, int ec,String ans, boolean[][] maze){
        if(sr<0 || sc <0){
            return;
        }
        if(sr > er){
            return;
        }
        if(sc>ec){
            return;
        }
        if(sr == er && sc == ec){
            System.out.println(ans);
            ans = "";
            return;
        }
        if(maze[sr][sc] == true){
            return;
        }

        maze[sr][sc] = true;
        ratInMaze(sr+1, sc, er, ec, ans+"r",maze);
        ratInMaze(sr, sc+1, er, ec,ans+"d",maze);
        ratInMaze(sr-1, sc, er, ec,ans+"u",maze);
        ratInMaze(sr, sc-1, er, ec,ans+"l",maze);
        maze[sr][sc] = false;
    }
    public static void main(String[] args) {
        boolean[][] arr = new boolean[3][3];
        ratInMaze(0, 0, 2, 2, "",arr);
    }
}




































