public class RatInMaze4 {
    static void findPath(int sr, int sc, int er, int ec, int[][] maze, String path){
        if(sr>er || sc>ec){
            return;
        }
        if(sr<0 || sc<0){
            return;
        }
        if(sr == er && sc == ec){
            System.out.println(path);
            path = "";
            return;
        }
        if(maze[sr][sc] == 0){
            return;
        }
        if(maze[sr][sc] == -1){
            return;
        }

        maze[sr][sc] = -1;

        findPath(sr+1, sc, er, ec, maze, path+"d");
        findPath(sr, sc+1, er, ec, maze, path+"r");
        findPath(sr-1, sc, er, ec, maze, path+"l");
        findPath(sr, sc-1, er, ec, maze, path+"u");

        maze[sr][sc] = 1;
    }
    public static void main(String[] args) {
        int[][] maze = {{1,0,1,1},
                        {1,1,1,1},
                        {1,1,0,1}};
        findPath(0, 0, maze.length-1, maze[0].length-1, maze, "");

    }   
}



































