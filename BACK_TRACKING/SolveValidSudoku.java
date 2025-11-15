public class SolveValidSudoku {
    public static void solveValidSudoku(char[][] board, int row , int col){
        if(row == board.length){
            for(int i = 0; i<board.length; i++){
                for(int j = 0; j<board.length; j++){
                    System.out.print(board[i][j]+" ");
                }System.out.println();
            }
            return;
        }
        else if(board[row][col] != '.'){
            if(col < board.length-1){
                solveValidSudoku(board, row, col+1);
            }else{
                solveValidSudoku(board, row+1, 0);
            }
        }else{         // board[row][col] = '.'
            for(char ch = '1'; ch<='9'; ch++){
                if(isValid(board, row, col, ch)){
                    board[row][col] = ch;
                    if(col < board.length-1){
                        solveValidSudoku(board, row, col+1);
                    }else{
                        solveValidSudoku(board, row+1, 0);
                    }
                    board[row][col] = '.';
                }
            }
        }

    }


    public static boolean isValid(char[][] board, int row, int col, char ch){
        int x = board.length/3;
        for(int i = 0; i<board.length; i++){
            if(ch == board[i][col]){
                return false;
            }
        }

        for(int i = 0; i<board.length; i++){
            if(ch == board[row][i]){
                return false;
            }
        }

        int i = row/x;
        int j = col/x;

        i = i*3;
        j = j*3;

        for(int l = i; l<i+3; l++){
            for(int m = j; m<j+3; m++){
                if(board[l][m] == ch){
                    return false;
                }
            }
        }

        return true;
    }



    public static void main(String[] args) {
        char[][] board =    {{'5', '3', '.', '.', '7', '.', '.', '.', '.'}
                            ,{'6', '.', '.', '1', '9', '5', '.', '.', '.'}
                            ,{'.', '9', '8', '.', '.', '.', '.', '6', '.'}
                            ,{'8', '.', '.', '.', '6', '.', '.', '.', '3'}
                            ,{'4', '.', '.', '8', '.', '3', '.', '.', '1'}
                            ,{'7', '.', '.', '.', '2', '.', '.', '.', '6'}
                            ,{'.', '6', '.', '.', '.', '.', '2', '8', '.'}
                            ,{'.', '.', '.', '4', '1', '9', '.', '.', '5'}
                            ,{'.', '.', '.', '.', '8', '.', '.', '7', '9'}};
        solveValidSudoku(board, 0, 0);
    }
}































