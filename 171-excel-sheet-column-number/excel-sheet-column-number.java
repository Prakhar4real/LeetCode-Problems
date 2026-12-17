class Solution {
    public int titleToNumber(String columnTitle) {
        int result=0;
        for(int i=0; i<columnTitle.length(); i++){
            int value=columnTitle.charAt(i)-'A' + 1; //convert 'A'->1, 'B'->2, ..., 'Z'->26
            result=result*26+value; //shift previous digits left
        }
        return result;
    }
}