import java.util.*;
public class bitwise{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int res=0;
        for(int i=0;i<n;i++)
        {
            int r=sc.nextInt();
         res=res^r;
        }
        System.out.print(res);

    }
}