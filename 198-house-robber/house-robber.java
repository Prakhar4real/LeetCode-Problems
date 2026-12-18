class Solution {
    // static int func(int[]nums, int ind){
    //     if(ind>=nums.length) return 0;

    //     int select= nums[ind] + func(num,ind+2);
    //     int notSelect= 0 + func(nums, ind+1);

    //     return Math.max(select, notSelect);
    // }

    // public int rob(int[] nums) {
    //     return func(nums,0);
    // }

    //TABULATION
    public int rob(int[] nums) {
        if(nums.length==1)return nums[0];

        int[]dp=new int[nums.length];
        dp[0]=nums[0];

        for(int i=1; i<nums.length; i++){
            int select= nums[i];
            if(i-2>=0){
                select=nums[i]+dp[i-2];
            }
            int notSelect= 0 + dp[i-1];

            dp[i]=Math.max(select, notSelect);
        }

        return dp[nums.length-1];
    }
}