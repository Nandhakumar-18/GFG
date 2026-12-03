class Solution {
    public String reverseWords(String s) {
        // Code here
        StringBuilder sb = new StringBuilder();
        for(String str : s.trim().split("\\s+")){
            Stack<Character> stack = new Stack<>();
            for(char ch : str.toCharArray()) stack.push(ch);
            while(!stack.isEmpty()) sb.append(stack.pop());
            sb.append(" ");
        }
        return sb.toString().trim();
    }
}
