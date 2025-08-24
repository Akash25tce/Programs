// longest substring even cnt and odd cnt
import java.util.*;
public class kmp
{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        int cnt=0;
        int finaly=0;
        String str=sc.nextLine();
        Set<Character> wrd=new HashSet<>(Arrays.asList('a','e','i','o','u','A','E','I','O','U'));
        Map<Integer,Integer> map=new HashMap<>();
         map.put(0,0);
        for(int i=0;i<str.length();i++)
        {
            if(wrd.contains((str.charAt(i))))
            {
                cnt-=1;
                if(!map.containsKey(cnt))
                {
                    map.put(cnt,i+1);
                }
                else{
                   int x=map.get(cnt);
                   finaly=Math.max(i-x+1,finaly);
                }
            }
            else{
                cnt+=1;
                if(!map.containsKey(cnt))
                {
                    map.put(cnt,i+1);
                }
                else{
                   int x=map.get(cnt);
                   finaly=Math.max(i-x+1,finaly);
                }
            
            }


        }
        System.out.print(finaly);
    }
}