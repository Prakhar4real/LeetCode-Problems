class Solution {
    public String resultingString(String s) {
        // if(s.length()==1) return s;
        // String ans="";
        // for(int i=0; i<s.length(); i++){
        //     if(Math.abs(s.charAt(i)-s.charAt(i+1))==1 || Math.abs(s.charAt(i)-s.charAt(i+1))==25){
        //         if(ans.length==2) return "";
        //         else ans=ans+s.substring(i+2);
        //     }
        //     else{
        //         ans=ans+s.charAt(i);
        //     }
        // }
        // return ans;

        Stack<Character> stack = new Stack<>();
        for(int i=0; i<s.length(); i++){
            if(stack.size()==0) stack.push(s.charAt(i));
            else if(  Math.abs(s.charAt(i)-stack.peek())==1 || Math.abs(s.charAt(i)-stack.peek())==25 ) stack.pop();
            else stack.push(s.charAt(i));
        }
        // for(char a:stack){     //Not feasible as TLE, use stringbuilder
        //     ans=ans+a;
        // }

        StringBuilder ans = new StringBuilder();
        for(char a:stack){
            ans.append(a);
        }       
        return ans.toString();
    }
}