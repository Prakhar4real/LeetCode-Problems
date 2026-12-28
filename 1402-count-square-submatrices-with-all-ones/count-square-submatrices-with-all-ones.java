class Solution {
    public int countSquares(int[][] matrix) {
        int count=0;
        int m=matrix.length, n=matrix[0].length;
        int[][]ans=new int[m][n];

        for(int i=0; i<n; i++) ans[0][i]=matrix[0][i]; //copy row 1 of matrix
        for(int j=1; j<m; j++) ans[j][0]=matrix[j][0]; //copy col 1 of matrix

        for(int i=1; i<m; i++){
            for(int j=1; j<n; j++){
                if(matrix[i][j]==1){
                    ans[i][j]=Math.min(ans[i-1][j], Math.min(ans[i][j-1], ans[i-1][j-1])) + 1 ;
                }
                else ans[i][j]=0;
            }
        }

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                count+=ans[i][j];
            }
        }

        return count;
    }
}