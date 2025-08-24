import java.util.*;
class Main
{
  public static void main(String[] args)
  {
    Scanner sc=new Scanner(System.in);
    int N=sc.nextInt();
    int arr[]=new int[N];
    int odd[]=new int[N];
    int even[]=new int[N];
    for(int index=0;index<N;index++)
    {
      arr[index]=sc.nextInt();
    }
    odd[0]=arr[0];
    even[0]=0;
    for(int index=1;index<N;index++)
    {
      odd[index]=even[index-1]+arr[index];
      if(odd[index-1]>odd[index])
      {
        odd[index]=odd[index-1];
      }
      even[index]=odd[index-1]+arr[index]*2;
       if(even[index-1]>even[index])
      {
        even[index]=even[index-1];
      }
    }
    if(odd[N-1]>even[N-1])
    {
      System.out.print(odd[N-1]);
      
    }
    else
    {
      System.out.print(even[N-1]);
    }
  }
}