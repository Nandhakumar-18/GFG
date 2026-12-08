class Solution {
    public int[] countOddEven(int[] arr) {
        // Code here
        int oddCount = 0, evenCount = 0;
        for(int n : arr){
            if(n % 2 == 1) oddCount++;
            else evenCount++;
        }
        return new int[]{oddCount, evenCount};
    }
}