class Solution {

    //RECURSION

    // static int func(int i, int j, List<List<Integer>> triangle){
    //     if(i==triangle.size()-1) return triangle.get(triangle.size()-1).get(j);
    // we need not to worry about j index valid, as movement of i never produces invalid j;

    //     int down= triangle.get(i).get(j) + func(i+1,j,triangle); //triangle[i][j] + func(i+1,j,triangle);
    //     int dia= triangle.get(i).get(j) + func(i+1,j+1,triangle); //triangle[i][j] + func(i+1,j+1,triangle);

    //     return Math.min(down,dia);
    // }
    // public int minimumTotal(List<List<Integer>> triangle) {
    //     return func(0,0,triangle);
    // }


    //MEMOIZATION

    // static int func(int i, int j, List<List<Integer>> triangle, int[][]dp){
    //     if(i==triangle.size()-1) return triangle.get(i).get(j);
    //     //we need not to worry about j index valid, as movement of i never produces invalid j;

    //     if(dp[i][j]!=-1) return dp[i][j];

    //     int down= triangle.get(i).get(j) + func(i+1,j,triangle, dp); //triangle[i][j] + func(i+1,j,triangle);
    //     int dia= triangle.get(i).get(j) + func(i+1,j+1,triangle, dp); //triangle[i][j] + func(i+1,j+1,triangle);

    //     return dp[i][j]=Math.min(down,dia);
    // }
    // public int minimumTotal(List<List<Integer>> triangle) {
    //     int[][] dp= new int[triangle.size()][triangle.size()];
    //     for(int[]row: dp){
    //         Arrays.fill(row, -1);
    //     }
    //     return func(0,0,triangle, dp);
    // }

    
    //TABULATION

    public int minimumTotal(List<List<Integer>> triangle) {
        int[][] dp= new int[triangle.size()][triangle.size()];
        
        //the base condition is slightly diff here, as for tabulation, in this problem we go from n-1 to 0.

        for(int j=0; j<triangle.get(triangle.size()-1).size(); j++){
            dp[triangle.size()-1][j]=triangle.get(triangle.size()-1).get(j);
        } //fill the last row of dp


        for(int i=triangle.size()-2; i>-1; i--){
            for(int j=0; j<=i; j++){

                int down= triangle.get(i).get(j)+dp[i+1][j];
                int dia= triangle.get(i).get(j)+dp[i+1][j+1];
                dp[i][j]=Math.min(down,dia);
            }
        }

        return dp[0][0];
    }
}