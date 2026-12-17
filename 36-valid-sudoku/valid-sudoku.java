class Solution {
    static boolean isSafe(char[][]board, int value, int row, int col){

        //rule 1:
        for(int j=0; j<9; j++){
            if(board[row][j]==value) return false;
        }

        //rule 2:
        for(int i=0; i<9; i++){
            if(board[i][col]==value) return false;
        }

        //rule 3:
        int startRow= row-row%3;
        int startCol= col-col%3;

        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){

                int realRow= startRow+i;
                int realCol= startCol+j;

                if(board[realRow][realCol]==value) return false;
            }
        }

        return true;
    }

    public boolean isValidSudoku(char[][] board) {
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){

                if(board[i][j]!='.'){

                char value=board[i][j];
                board[i][j]='.'; //so that it does not compare to itself;
                boolean valid=isSafe(board,value,i,j);
                board[i][j]=value; //restore it back

                if(!valid) return false;
                }
            }
        }
        return true;
    }
}