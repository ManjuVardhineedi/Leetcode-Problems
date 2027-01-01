class Solution {
    public int longestPalindrome(String s) {
        Map<Character,Integer> map=new HashMap<>();
        int n=s.length();
        for(int i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int length=0;
        int odd=0;
        for(Map.Entry<Character,Integer> entry:map.entrySet())
        {
            int count=entry.getValue();
            if(count%2==0)
            {
               length+=count; 
            }
            else
            {
                length+=count-1;
                odd++;
            }
        }
        if(odd>0)
        {
            length+=1;
        }
        return length;
    }
}