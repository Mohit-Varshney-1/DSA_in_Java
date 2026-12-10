class Solution {
    public boolean isValid(String s) {
        Deque <Character> str = new ArrayDeque<>();
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '(' || s.charAt(i) =='{' || s.charAt(i) =='['){
                str.push(s.charAt(i));
            }else{
                if(str.isEmpty()){
                    return false;
                }
                if(str.peek() == '(' && s.charAt(i) == ')'|| 
                str.peek() == '[' && s.charAt(i) == ']'||
                str.peek() == '{' && s.charAt(i) == '}'){
                    str.pop();
                }else{
                    return false;
                }
            }
        }
        if(str.isEmpty()){
            return true;
        }else{
            return false;
        }
    }
}