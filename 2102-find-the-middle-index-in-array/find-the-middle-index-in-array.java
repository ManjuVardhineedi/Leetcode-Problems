class Solution {
    public int findMiddleIndex(int[] nums) {
    int right=nums.length-1;
    int left=0;
    int total=0;
    for(int num:nums)
    {
        total+=num;
    }
    for(int i=0;i<nums.length;i++)
    {
        
        right=total-left-nums[i];
        if(right==left)
        {
            return i;
        }
        left+=nums[i];
    }   
    return -1; 
    }
}