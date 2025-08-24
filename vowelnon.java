import java.util.*;
class vowelnon{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int K=sc.nextInt();
        int cnt=0,left=0,right=K-1,curr=0;
        Set<Character> set=new HashSet<>(Arrays.asList('a','e','i','o','u','A','E','I','O','U'));
        for(int index=0;index<K-1;index++)
        {
            if(set.contains(str.charAt(index)))
            {
                curr++;
            }
        }
         if(curr==K)
            {
                cnt++;
            }
        for(int index=K;index<str.length();index++)
        {
            if(curr==K)
            {
            cnt++;
            if(set.contains(str.charAt(index-X)))
            {
                curr--;
            }
            }
            if(set.contains(str.charAt(index)))
            {
                right=index;
                curr++;
            }
        }
        System.out.print(cnt);
    }
}