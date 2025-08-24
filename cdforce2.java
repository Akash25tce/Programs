import java.util.*;
public class cdforce2{
    static public void solve()
    {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int K=sc.nextInt();
        int tar=sc.nextInt();
        long a[]=new long[N];
        long b[]=new long[N*K];
        for(int i=0;i<N;i++)
        {
            a[i]=sc.nextInt();
        }
        int ind=0;
        for(int i=0;i<K;i++)
        {
            for(int j=0;j<N;j++)
            {
                b[ind]=a[j];
                ind++;
            }
        }
       // System.out.println(b[3]);
       int index=-1;
       int tot=0;
       for(int i=0;i<N*K;i++)
       {
        tot+=b[i];
        if(tot>=tar)
        {
            index=i;
            break;
        }
       }
        System.out.println(index>=0?N*K-index:0);
    }
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int cases=sc.nextInt();
        for(int i=0;i<cases;i++)
        {
            solve();
        }
    }
}