class Solution {
    public String removePair(String s) {
        // code here
        Stack<Character> stack = new Stack<>();
        for(char ch : s.trim().toCharArray()){
            if(!stack.isEmpty() && stack.peek() == ch) stack.pop();
            else stack.push(ch);
        }
        if(stack.isEmpty()) return "-1";
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()) sb.append(stack.pop());
        return sb.reverse().toString();
    }
}