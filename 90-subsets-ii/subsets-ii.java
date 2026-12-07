class Solution {
    static void func(int index,int n,int[] nums,List<Integer>list,List<List<Integer>> ans){
        if(index==n){
            ans.add(new ArrayList<>(list));//store an independent copy of the current subset, be careful as java stores refernece to real list, so when editing 'list', 'ans' will also be affected.
            return;
        }
        list.add(nums[index]);
        func(index+1,n,nums,list,ans);
        
        list.remove(list.size()-1);

        int nextIndex=index+1;
        while(nextIndex<n && nums[nextIndex]== nums[index]) nextIndex++;
        func(nextIndex,n,nums,list,ans);
        
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<Integer>list=new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        func(0,nums.length,nums,list,ans);
        return ans;
    }
}