class Solution {
    static void func(int index, int[]nums, int n, List<Integer>list, List<List<Integer>>res, int k){
        if(list.size()==k){
            res.add(new ArrayList<>(list));
            return;
        }
        if(index==n) return;

        list.add(nums[index]);
        func(index+1,nums,nums.length,list,res,k);

        list.remove(list.size()-1);
        func(index+1,nums,nums.length,list,res,k);
    }
    public List<List<Integer>> combine(int n, int k) {
        int[] nums= new int[n];
        for(int i=0; i<n; i++) nums[i]=i+1;
        List<Integer> list= new ArrayList<>();
        List<List<Integer>> res= new ArrayList<>();
        func(0,nums,nums.length,list,res,k);
        return res;

    }
}