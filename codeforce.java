import java.util.*;
class Main{
    private int check(int x,int y,int r)
    {
      if((x*x+y*y)<=r*r)
      {
        return 1;
      }
      return 0;
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int time=sc.nextInt();
        int left,right;
        while(time>0)
        {
        int N=sc.nextInt();
        int M=sc.nextInt();
        Set<String> set=new HashSet<>();
        int cen[]=new int[N];
        for(int index=0;index<N;index++)
        {
            cen[index]=sc.nextInt();
        }
        int rad[]=new int[N];
        for(int index=0;index<N;index++)
        {
            rad[index]=sc.nextInt();
        }
        for(int index=0;index<N;index++)
         
            for(int base=0;base<=rad[index];base++)
            {
                for(int height=0;height<=rad[index];height++)
                {
                     left=cen[index]+base;
                     right=cen[index]-base;
                     if(set.contains(left))
                     {
                        continue;
                     }
                     else{
                     int val=check(x,y,rad[index]);
                     val==1?set.add("0"+left):;
                     }
                }

                
            }
           
        time--;
        }

    }
}
