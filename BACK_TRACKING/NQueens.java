public class NQueens {
    public static void GetN_QueenMap(char[][] board, int row){
        if(row == board.length){
            for(int i = 0; i<board.length; i++){
                for(int j = 0; j<board.length; j++){
                    System.out.print(board[i][j]+" ");
                }
                System.out.println();
            }
            System.out.println("");
            return;
        }
        for(int j = 0; j<board.length; j++){
            if(isValid(board, row, j)){
                board[row][j] = 'Q';
                GetN_QueenMap(board, row+1);
                board[row][j] = 'X';
            }
        }
    }

    public static boolean isValid(char[][] board, int row, int col){
        for(int i = 0; i<board.length; i++){
            if(board[row][i] == 'Q'){
                return false;
            }
        }
        for(int i = 0; i<board.length; i++){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        // check for North - wast
        int i = row;
        int j = col;
        while(i>=0 && j>=0){
            if(board[i][j] == 'Q'){
                return false;
            }
            i--;
            j--;
        }

        // check for south - East
        i = row;
        j = col;
        while(i<board.length && j<board.length){
            if(board[i][j] == 'Q'){
                return false;
            }
            i++;
            j++;
        }

        // check for South - West
        i = row;
        j = col;
        while(i<board.length && j>=0){
            if(board[i][j] == 'Q'){
                return false;
            }
            i++;
            j--;
        }


        // check for North - East
        i = row;
        j = col;
        while(i>=0 && j<board.length){
            if(board[i][j] == 'Q'){
                return false;
            }
            i--;
            j++;
        }

        return true;
    }

    public static void main(String[] args) {
        char[][] ch = new char[4][4];
        for(int i = 0; i<ch.length; i++){
            for(int j = 0; j<ch.length; j++){
                ch[i][j] = 'X';
            }
        }
        GetN_QueenMap(ch, 0);
    }
}






































