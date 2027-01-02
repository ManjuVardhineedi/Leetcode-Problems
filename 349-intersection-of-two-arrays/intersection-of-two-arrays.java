class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
       Set<Integer> set=new HashSet<>();
       Set<Integer> set2=new HashSet<>();
       int n1=nums1.length;
       int n2=nums2.length;
       for(int i=0;i<n1;i++)
       {
        int x=nums1[i];
        set.add(x);
       }
       for(int i=0;i<n2;i++)
       {
        int y=nums2[i];
        if(set.contains(y)){
            set2.add(y);
        }
       }
       int id=0;
       int result[]=new int[set2.size()];
       for(int num:set2)
       {
        result[id++]=num;
       }
       return result;
    }
}