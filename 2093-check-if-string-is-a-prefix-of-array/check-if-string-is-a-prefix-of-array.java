class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str=new StringBuilder();

        for(String word:words){
            str.append(word);
            if(str.length()==s.length()) return str.toString().equals(s);
            if(str.length()>s.length()) return false;
        }
        return false;
    }
}