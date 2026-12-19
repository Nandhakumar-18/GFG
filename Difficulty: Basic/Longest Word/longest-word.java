class Solution {
    public String longest(String[] arr) {
        // code here
        int maxLen = Integer.MIN_VALUE;
        String res = arr[0];
        for(String str : arr){
            if(str.length() > maxLen){
                maxLen = str.length();
                res = str;
            }
        }
        return res;
    }
}