import java.util.*;
public class minwin
{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String T=sc.nextLine();
        Map<Character,Integer>map=new HashMap<>();
        for(int i=0;i<T.length();i++)
        {
            if(!map.contains(T.charAt(i)))
            {
                map.put(T.charAt(i),1);
            }
            else{
                map.put(T.charAt(i),map.get(T.charAt(i))+1);
            }
        }
        int minlen=Integer.MAX_LENGTH;
        int cnt=T.length(),minst=0,st=0;
        for(int i=0;i<str.length();i++)
        {
            if(map.contains(str.charAt(i))&& cnt>0)
            {
                   map.put(str.charAt(i),map.get(str.charAt(i))-1);
                   cnt--;
            }
            if(cnt==0)
            {
                int currlen=i-st+1;
                if(currlen<minlen)
                {
                minst=st;
                minlen=currlen;
                cnt=t.length();
                }
            }

         }
    }

    }
