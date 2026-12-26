class Solution {
    // static int solve(int[][] grid, int row, int c1, int c2){
    //     if(row>=grid.length) return 0;

    //     int cherry=grid[row][c1];
    //     if(c1!=c2){ //same row nahi honi chahiye, then only take cherry of both robots.
    //         cherry=cherry+grid[row][c2];
    //     }

    //     int ans=0;

    //     for(int i=-1; i<=1; i++){
    //         for(int j=-1; j<=1; j++){
    //             int newRow=row+1;
    //             int newCol1=c1+i;
    //             int newCol2=c2+j;

    //             if(newCol1>=0 && newCol1<grid[0].length && newCol2>=0 && newCol2<grid[0].length)
    //             ans= Math.max(ans, solve(grid, newRow, newCol1, newCol2));
    //         }
    //     }
    //     return cherry+ans;
    // }
    // public int cherryPickup(int[][] grid) {
    //     int n= grid[0].length;
    //     return solve(grid, 0, 0, n-1);
    // }


    //MEMOIZATION

    static int solve(int[][] grid, int row, int c1, int c2, int[][][] dp){
        if(row>=grid.length) return 0;

        if(dp[row][c1][c2]!=-1) return dp[row][c1][c2];

        int cherry=grid[row][c1];
        if(c1!=c2){ //same row nahi honi chahiye, then only take cherry of both robots.
            cherry=cherry+grid[row][c2];
        }

        int ans=0;

        for(int i=-1; i<=1; i++){
            for(int j=-1; j<=1; j++){
                int newRow=row+1;
                int newCol1=c1+i;
                int newCol2=c2+j;

                if(newCol1>=0 && newCol1<grid[0].length && newCol2>=0 && newCol2<grid[0].length)
                ans= Math.max(ans, solve(grid, newRow, newCol1, newCol2, dp));
            }
        }
        return dp[row][c1][c2]=cherry+ans;
    }
    public int cherryPickup(int[][] grid) {
        int[][][] dp= new int[71][71][71];
        int n= grid[0].length;

        for(int[][] matrix: dp){
            for(int[] row: matrix){
                Arrays.fill(row,-1);
            }
        }
        return solve(grid, 0, 0, n-1, dp);
    }
}