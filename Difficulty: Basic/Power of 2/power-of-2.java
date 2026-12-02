class Solution {
    public boolean isPowerofTwo(int n) {
        // code here
        if(n == 1 || n == 2) return true;
        for(int i = 2; i <= Math.sqrt(n) + 1; i++){
            if(Math.pow(2,i) == n) return true;
        }
        return false;
    }
}