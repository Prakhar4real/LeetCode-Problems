class Solution {
    public int secondHighest(String s) {
        int large=-1, sec=-1;

        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);

            if(Character.isDigit(ch)){
                int num=ch-'0';

                if(num>large){
                    sec=large;
                    large=num;
                }
                else if(num<large && num>sec){
                    sec=num;
                }
            }
        }

        return sec;
    }
}