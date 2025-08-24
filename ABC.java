import java.util.*;
class ABC
{
  public static void main(String args[])
  {
    Scanner sc=new Scanner(System.in);
    int L[]=new int[26];
    int R[]=new int[26];
    int cnt=0;
    String str=sc.nextLine();
    int point=0;
    int len=str.length();
    for(int i=0;i<len;i++)
    {
      char ch=str.charAt(i);
      R[ch-'A']=R[ch-'A']+1;
    }
    while(point<len)
    {
    char ch=str.charAt(point);
    R[ch-'A']=R[ch-'A']-1;
    if(ch-'A'>0)
    {
        char ch1=str.charAt(point-1);
        L[ch1-'A']=L[ch1-'A']+1;
        //R[ch1-'A']=R[ch1-'A']-1;
    }
    int tot=0;
    for(int i=0;i<26;i++)
    {
       tot+=L[i]*R[i];
    }
    cnt+=tot;
    point++;
    } 
System.out.println(cnt);
  }
}