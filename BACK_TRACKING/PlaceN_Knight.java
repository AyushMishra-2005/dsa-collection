public class PlaceN_Knight {
    static int number = 8;
    public static void GetN_KnightMap(char[][] board, int row, int col, int num){
        if(row == board.length){
            if(num == number){
                for(int i = 0; i<board.length; i++){
                    for(int j = 0; j<board.length; j++){
                        System.out.print(board[i][j]);
                    }System.out.println();
                }System.out.println("\n");
            }
            return;
        }
        else if(isValid(board, row, col)){
            board[row][col] = 'k';
            if(col < board.length-1){
                GetN_KnightMap(board, row, col+1, num+1);
            }else{
                GetN_KnightMap(board, row+1, 0, num+1);
            }
            board[row][col] = 'x';
        }

        if(col < board.length-1){
            GetN_KnightMap(board, row, col+1, num);
        }else{
            GetN_KnightMap(board, row+1, 0, num);
        }
    }

    public static boolean isValid(char[][] grid, int row, int col){
        int n = grid.length;
        // 2up 1right
        int i = row-2;
        int j = col+1;
        if((i>=0 && j<n) && (grid[i][j] == 'k')){
            return false;
        }

        // 2up 1left
        i = row-2;
        j = col-1;
        if((i>=0 && j>=0) && (grid[i][j] =='k')){
            return false;
        }

        // 2down 1right
        i = row+2;
        j = col+1;
        if((i<n && j<n) && (grid[i][j] == 'k')){
            return false;
        }

        //2down 1left
        i = row+2;
        j = col-1;
        if((i<n && j>=0) && (grid[i][j] == 'k')){
            return false;
        }

        //2right 1up
        i = row-1;
        j = col+2;
        if((i>=0 && j<n) && (grid[i][j] == 'k')){
            return false;
        }

        //2right 1down
        i = row+1;
        j = col+2;
        if((i<n && j<n) && (grid[i][j] == 'k')){
            return false;
        }

        //2left 1down
        i = row+1;
        j = col-2;
        if((i<n && j>=0) && (grid[i][j] == 'k')){
            return false;
        }

        //2left 1up
        i = row-1;
        j = col-2;
        if((i>=0 && j>=0) && (grid[i][j] =='k')){
            return false;
        }

        return true;
    }
    public static void main(String[] args) {
        int n = 4;
        char[][] ch = new char[n][n];
        for(int i = 0; i<ch.length; i++){
            for(int j = 0; j<ch.length; j++){
                ch[i][j] = 'x';
            }
        }
        GetN_KnightMap(ch, 0,0,0);
    }
}






































