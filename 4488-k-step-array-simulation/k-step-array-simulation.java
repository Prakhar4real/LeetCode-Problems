class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int count=0;
        while(count<k){
            int[] updated=new int[nums.length];

            for(int i=0; i<nums.length; i++) updated[i]=nums[i];

            for (int i=0; i<nums.length; i++){
                if(i>0 && nums[i]>nums[i-1]) updated[i]++;
                if(i<nums.length-1 && nums[i]<=nums[i+1]) updated[i]--;
            }
            count++;
            nums=updated;
        }
        return nums;
    }
}