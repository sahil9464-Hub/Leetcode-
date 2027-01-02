class Solution {
    int index = 0;
    public int calculate(String s) {
        return helper(s);
    }

    public int helper(String s){
        int result = 0;
        int number = 0;
        int sign = 1;

        while(index < s.length()){
            char ch = s.charAt(index);
            index++;

            if(Character.isDigit(ch)){
                number = number * 10 + (ch - '0');
            } 
            else if(ch == '+'){
                result += sign * number;
                number = 0;
                sign = 1;
            }
            else if(ch == '-'){
                result += sign * number;
                number = 0;
                sign = -1;
            }
            else if(ch == '('){
                number = helper(s);
            }
            else if(ch == ')'){
                result += sign * number;
                return result;
            }
        }
        result += sign * number;
        return result;
    }
}
