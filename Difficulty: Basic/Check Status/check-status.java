class Solution {
    public boolean checkStatus(int a, int b, int flag) {
        // code here
        return ((a < 0 ^ b < 0) && flag == 0) || (a < 0 && b < 0 && flag == 1);
    }
}