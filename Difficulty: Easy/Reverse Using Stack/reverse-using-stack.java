class Solution {
    public String reverse(String S) {
        // code here
        StringBuilder sb = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        for(char ch : S.trim().toCharArray()) stack.push(ch);
        while(!stack.isEmpty()) sb.append(stack.pop());
        return sb.toString();
    }
}