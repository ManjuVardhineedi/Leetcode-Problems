class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer,Integer> map=new HashMap<>();
        int n=arr.length;
        for(int i=0;i<n;i++)
        {
            int num=arr[i];
            map.put(num,map.getOrDefault(num,0)+1);
        }
        Set<Integer> set=new HashSet<>();
        for(int nums:map.values())
        {
            if(set.contains(nums))
            {
                return false;
            }
            set.add(nums);
        }
        return true;
    }
}