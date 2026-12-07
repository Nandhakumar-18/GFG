class Solution {
    public int countMultiples(int[] arr, int k) {
        // code here
        int count = 0;
        for(int i = 1; i <= k; i++){
            for(int n : arr){
                if(i % n == 0){
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}