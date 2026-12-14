class Solution {
    static boolean safe(int i, int j, int n, char[][] board){
        int row=i, col=j;

        //humlog queens left to right bhar rhe hain, that means we dont have to check the safety of right side that includes all upper right diagonal, right and lower right diagonal(jo queens abhi place hui hi nhi hai, usse kyun check karna). We only have to take care of the queens that had been already placed before.

        //left
        while(col>=0){
            if(board[row][col]=='Q') return false; //check karo kahin same row mein queen toh nhi hai
            col--;
        }
        row=i; col=j; //re-initialised after using.

        //upper left diagonal
        while(row>=0 && col>=0){
            if(board[row][col]=='Q') return false;
            row--;col--;
        }
        row=i; col=j;

        //lower left diagonal
        while(row<n && col>=0){
            if(board[row][col]=='Q') return false;
            row++; col--;
        }
        return true;
    }
    static void func(int n, char[][] board, List<List<String>> ans, int colIndex){
        if(colIndex>=n){
            List<String>list=new ArrayList<>();
            for(int i=0; i<n; i++){
                list.add(new String(board[i]));
            }
            ans.add(list);
            return;
        }
        for(int i=0; i<n; i++){
            //we will place our queen to each cell of the 1st coln, after which recursion will take care.
            if(safe(i,colIndex,n,board)){
                board[i][colIndex]='Q'; //each cell of 1st col; 

                func(n,board,ans,colIndex+1);

                board[i][colIndex]='.'; //remove the queen / backtracking
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans= new ArrayList<>();
        char[][] board=new char[n][n];
        int colIndex=0;

        for(int i=0; i<n; i++) Arrays.fill(board[i],'.'); //fill entire board with '.'; Arrays.fill(board,'.') only works for 1D array.

        func(n,board,ans,colIndex);
        return ans;
        
    }
}