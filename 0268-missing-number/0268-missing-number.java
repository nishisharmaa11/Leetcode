class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int actual=0;
        int expectedsum=n*(n+1)/2;
        for(int i=0;i<n;i++){
            actual=actual+nums[i];
        }
    return expectedsum-actual;
    }
}