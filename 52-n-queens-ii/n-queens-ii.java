class Solution {

    //TO CHECK SAFE POSITION FOR ADDING QUEEN
    static boolean isSafe(int n, char[][]board, int i, int colIndex){
        int rowInd=i;
        int colInd=colIndex;

        //upper left diagonal
        while(rowInd>=0 && colInd>=0){
            if(board[rowInd][colInd]=='Q') return false;
            rowInd--;
            colInd--;
        }
        rowInd=i;
        colInd=colIndex;

        //left
        while(colInd>=0){
            if(board[rowInd][colInd]=='Q') return false;
            colInd--;
        }
        rowInd=i;
        colInd=colIndex;

        //lower left diagonal
        while(rowInd<n && colInd>=0){
            if(board[rowInd][colInd]=='Q') return false;
            colInd--;
            rowInd++;
        }
        rowInd=i;
        colInd=colIndex;

        return true;
    }


    //A FUNCTION TO CHECK VALID POSITION AND TO PLACE QUEEN
    static int func(int n, char[][]board, int colIndex){
        if(colIndex>=n){
            return 1;
        }
        int count=0;

        for(int i=0; i<n; i++){
            if(isSafe(n,board,i,colIndex)){

                //filling 1st cell of each column, rest recursion will take care.
                board[i][colIndex]='Q';

                count+= func(n,board,colIndex+1);

                board[i][colIndex]='.';
            }   
        }
        return count;
    }

    public int totalNQueens(int n) {
        char[][] board= new char[n][n];
        int colIndex=0;

        for(char[] row: board) Arrays.fill(row, '.');

        return func(n,board,colIndex);
    }
}