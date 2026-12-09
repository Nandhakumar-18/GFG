class Solution {
    public int divCountSum(int n) {
        // code here
        int count = 0;
        for (int i = 1; i <= n; i++) count += n / i;
        return count;
    }
}