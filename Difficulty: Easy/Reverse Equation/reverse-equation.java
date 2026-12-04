class Solution {

    String reverseEqn(String s) {
        // code here
        StringBuilder sb = new StringBuilder();
        Stack<String> stack = new Stack<>();
        String num = "";
        for(char ch : s.toCharArray()){
            if(ch >= '0' && ch <= '9') num += ch;
            else{
                stack.push(num);
                stack.push(String.valueOf(ch));
                num = "";
            }
        }
        if(!num.isEmpty()) stack.push(num);
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        return sb.toString();
    }
}