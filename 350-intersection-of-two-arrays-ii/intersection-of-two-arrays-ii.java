class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
      List<Integer> list=new ArrayList<>();
      int n1=nums1.length;
      int n2=nums2.length;
      boolean used[]=new boolean[n2];
      for(int i=0;i<n1;i++) 
      {
        int x=nums1[i];
        for(int j=0;j<n2;j++)
        {
           
            if(!used[j]&&x==nums2[j])
            {
                list.add(x);
                used[j]=true;
                break;
            }
        }
      }
      int result[]=new int[list.size()];
      for(int i=0;i<list.size();i++)
      {
        result[i]=list.get(i);
      } 
      return result;
    }
}