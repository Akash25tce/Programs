import java.util.*;

class binsrch
{
    public static int binry(int arr[],int tar) 
    {
        int low=0;
        int high=arr.length-1;
        
        while(low<high)
        {
        int mid=(low+high)/2;
        if(arr[mid]==tar)
        return mid;
        else if(arr[mid]<tar)
        low=mid+1;
        else
        high=mid-1;
        }
        return low+1;
    }
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        int  N=sc.nextInt();
        int tar=sc.nextInt();
        int arr[]=new int[N];
        for(int i=0;i<N;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println(binry(arr,tar));
    }
}