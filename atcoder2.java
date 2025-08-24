import java.util.*;
class atcoder2
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        int N=Integer.parseInt(sc.nextLine());
        String wrd=sc.nextLine();
        //int arr[]=new int[N];
        int tot_ones=0;
        for(char ch:wrd.toCharArray())
        {
            if(ch=='1')
            {
                tot_ones++;
            }
        }
        //int left=0;
       // int right=tot_ones;
        int curr=0;
        long swap=0;
        for(int ctr=0;ctr<N;ctr++)
        {
            if(wrd.charAt(ctr)=='1')
            {
                curr++;
               // Right=;
            }
            else{
                swap+=Math.min(curr,tot_ones-curr);
            }
            
        }
System.out.print(swap);

    }
}