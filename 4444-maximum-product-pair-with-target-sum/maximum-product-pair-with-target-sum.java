class Solution {
    public int[] maxProductPair(int[] nums, int target) {
        int[] ans= new int[2];
        Arrays.fill(ans,-1);
        int max=Integer.MIN_VALUE;

        for(int i=0; i<nums.length; i++){
            for(int j=0; j<nums.length; j++){
                if(i==j) continue;
                if(nums[i]+nums[j]==target && nums[i]>nums[j]){
                    if(max<nums[i]*nums[j]){
                        max=nums[i]*nums[j];
                        ans[0]=i; ans[1]=j;
                    }
                }
            }
        }
        return ans;
    }
}