class Solution {
    public boolean solution(String s) {
        boolean answer = true;
        int n = s.length();
        if(n==4 || n==6){
            answer = true;
        }
        else{
            answer = false;
            return answer;
        }
        
        for(char a : s.toCharArray()){
            if(Character.isDigit(a)){
                answer = true;
            }
            else{
                answer = false;
                break;
            }
        }
        return answer;
    }
}