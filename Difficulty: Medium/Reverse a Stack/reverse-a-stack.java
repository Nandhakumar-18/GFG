class Solution {
    public void reverseStack(Stack<Integer> st) {
        // code here
        Stack<Integer> nums = new Stack<>();
        while(!st.isEmpty()){
            int temp = st.pop();
            nums.push(temp);
        }
        for(int n: nums) st.push(n);
    }
}