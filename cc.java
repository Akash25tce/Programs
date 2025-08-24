import java.util.*;
class cc
{
public static void main(String []args)
{
    Scanner sc=new Scanner(System.in);
    System.out.println("hello cc enter size");
    int a=sc.nextInt();
    int arr[]=new int[a];
    for(int i=0;i<a;i++)
    {
        arr[i]=sc.nextInt();
    }
    //Collections- List,Map,Set
    arr[0].charAt(0);
    System.out.print(arr[0]+" "+arr[1]);
}
}
for(int i=0;i<7;i++)
{
    if(arr[i].charAt(0)=='a')
    {
        System.out.print(arr[i]);
    }
}
input-[akash,bala,cc,demo,eagle,eat,args];
output-akash,args
       bala
       cc
       demo
       eagle,eat