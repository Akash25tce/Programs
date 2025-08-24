//head double
import java.util.*;
public class ex3
{
    static void rec(int n)
    {
        if(n==0)
        {
            return;
        }
       int c=n%10;
       n/=10;
       rec(n);
        System.out.print(c*2+" ");

    }
    public static void main(String args[])
    {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        rec(n);

    }
}