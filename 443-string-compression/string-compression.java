class Solution {
    public int compress(char[] chars) {
      StringBuilder sb=new StringBuilder();
      int i=0;
      
      while(i<chars.length)
{
    int count=0;
      char ch=chars[i];
    
    while(i<chars.length&&chars[i]==ch)
    {
        
        count++;
        i++;
    }
        sb.append(ch);
        if(count>1)
        {
            sb.append(count);
        }
    
    }for(int j=0;j<sb.length();j++)
    {
        chars[j]=sb.charAt(j);
    }
    return sb.length();
    }
}