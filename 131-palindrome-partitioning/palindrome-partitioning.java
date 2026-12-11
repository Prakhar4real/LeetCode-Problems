class Solution {
    static boolean palindrome(String s){
    int low=0, high=s.length()-1;

    while(low<high){
        if(s.charAt(low)!=s.charAt(high)){
            return false;
        }
        low++;
        high--;
    }
    return true;
    }

    static void func(int index,String s, List<String>list, List<List<String>>ans){
        if(index==s.length()){
            ans.add(new ArrayList<>(list)); //if index=len(), we are 100% that the list has palindrome strings, and add to ans.
            return;
        }
        for(int i=index; i<s.length(); i++){

            if(palindrome(s.substring(index,i+1))){ //substring add tabhi karo jab woh palindrome ho

                list.add(s.substring(index,i+1));

                func(i+1,s,list,ans);

                list.remove(list.size()-1);
            }
        }
    }

    public List<List<String>> partition(String s) {
        List<List<String>>ans=new ArrayList<>();
        List<String>list=new ArrayList<>();
        func(0,s,list,ans);
        return ans;
    }
}