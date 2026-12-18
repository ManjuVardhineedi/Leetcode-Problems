class Solution {
    public int[] topKFrequent(int[] nums, int k) {
     Map<Integer,Integer> map=new HashMap<>();
     List<Integer> list=new ArrayList<>();
     for(int num:nums)
     {
        map.put(num,map.getOrDefault(num,0)+1);
     }  
     for(int num:map.keySet())
     {
        

            list.add(num);
        
     } 
     list.sort((a,b)->Integer.compare(map.get(b),map.get(a)));
     int result[]=new int[k];
     for(int i=0;i<k;i++)
     {
        result[i]=list.get(i);
     }
     return result;
    }
}