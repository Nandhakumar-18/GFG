class Solution {
    public boolean isVowel(char ch) {
        // code here
        String vowels = "aeiouAEIOU";
        if(vowels.indexOf(ch) == -1) return false;
        return true;
    }
}