import java.util.*;
class hcf
{
    public static void main(String [] args)
    {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]=new int[n];
    for(int ind=0;ind<n;ind++)
    {
        arr[ind]=sc.nextInt();
    }
    int gcd=arr[0];
    solve(arr,gcd,0,n);
    }
    private static void solve(int arr[],int gcd,int ind,int n)
    {
    if(ind==n)
    return;
    int min=Math.min(gcd,arr[ind+1]);
    for(int index=min;index>0;index--)
    {
        if(gcd%index==0 && arr[ind+1]%index==0)
        {
           gcd=index;
           break;
        }
    }
    solve(arr,gcd,ind+1,n);
    System.out.print(gcd);
    }

    

}