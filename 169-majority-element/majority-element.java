class Solution {
    public int majorityElement(int[] nums) {
    Map<Integer,Integer> map=new HashMap<>();
    int n=nums.length;
    for(int i=0;i<n;i++)
    {
        int x=nums[i];
        map.put(x,map.getOrDefault(x,0)+1);
    }
    for(Map.Entry<Integer,Integer> entry:map.entrySet())
    {
        int count=entry.getValue();
        if(count>n/2)
        {
            return entry.getKey();
        }
    }
    return -1;
    }
}