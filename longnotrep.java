//wrong ccode
class Solution {
    public int lengthOfLongestSubstring(String s) {
         int num=0,max=0;
         if(s.length()==0)
            return 0;
         if(s.charAt(0)==' ')
            return 1;
         for(int i=0;i<s.length();i++)
         {
            char ch=s.charAt(i);
            int cnt=0;
            int temp=num;
            if((temp&(1<<ch-'0'))!=0)
            {
                while(temp!=0)
                {
                    temp=temp&(temp-1);
                    cnt++;
                    System.out.print(cnt);
                }
                max=Math.max(max,cnt);
                num=0;
            }
            num|=(1<<ch-'0');
         }
return max;
    }
}