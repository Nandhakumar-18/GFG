class Solution {
    public String removeOuter(String s) {
        // code here
        StringBuilder sb = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        for(char ch : s.toCharArray()){
            if(ch == ')') stack.pop();
            if(!stack.isEmpty()) sb.append(ch);
            if(ch == '(') stack.push(ch);
        }
        return sb.toString();
    }
}