class Solution {

    // //Recursion
    // static int func(int index,int[] nums, int n){
    //     if(index>=n) return 0;
        
    //     int select= nums[index] + func(index+2,nums,nums.length);
    //     int skip= 0 + func(index+1,nums,nums.length); //if you dont rob the current house, money is "0" and you move to the next house.

    //     return Math.max(select,skip);
    // }
    // public int rob(int[] nums) {
    //     int money=func(0,nums,nums.length);
    //     return money;
    // }


    //Memoization
    static int func(int index,int[] nums, int n, int[] dp){
        if(index>=n) return 0;

        if(dp[index]!=-1) return dp[index];
        
        int select= nums[index] + func(index+2,nums,nums.length,dp);
        int skip= 0 + func(index+1,nums,nums.length, dp); 

        return dp[index]=Math.max(select,skip);

    }
    public int rob(int[] nums) {
        int[] dp= new int[nums.length+1];
        Arrays.fill(dp,-1);
        int money=func(0,nums,nums.length, dp);
        return money;
    }
}