class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int windows=0;
       for(int i=0;i<k;i++)
       {
        windows+=nums[i];
       } 
       int max=windows;
       for(int i=k;i<nums.length;i++)
       {
        windows+=nums[i]-nums[i-k];
        max=Math.max(max,windows);
       }
       return (double) max/k;
    }
}