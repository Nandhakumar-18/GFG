class Solution {
    
    public static boolean isPalinArray(int[] arr) {
        // code here.
        for(int n : arr){
            if(!isPalindrome(n)) return false;
        }
        return true;
    }
    
    static boolean isPalindrome(int num){
        int temp = num;
        if (temp < 0 || (temp % 10 == 0 && temp != 0)) return false;
        long reversed = 0;
        while(temp > 0){
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            temp /= 10;
        }
        return reversed == num;
    }
    
}