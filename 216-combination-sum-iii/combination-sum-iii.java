class Solution {
    static void func(int index, int len, int[]nums, List<Integer>list, List<List<Integer>>res, int sum, int k, int target){
        if(sum==target && list.size()==k){
            res.add(new ArrayList<>(list));
            return;
        }
        if(sum>target || list.size()>k || index==len) return;

        list.add(nums[index]);
        sum=sum+nums[index];
        func(index+1,len,nums,list,res,sum,k,target);

        list.remove(list.size()-1);
        sum=sum-nums[index];
        func(index+1,len,nums,list,res,sum,k,target);
    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        int[] nums={1,2,3,4,5,6,7,8,9};
        int len=nums.length;
        int sum=0;
        List<Integer>list=new ArrayList<>();
        List<List<Integer>>res=new ArrayList<>();
        func(0,len,nums,list,res,sum,k,n);
        return res; 
    }
}