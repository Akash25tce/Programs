//tail double reverse order
import java.util.*;
public class ex4
{
    static void rec(int n)
    {
        if(n==0)
        {
            return;
        }
       int c=n%10;
       n/=10;
       System.out.print(c*2+" ");
       rec(n);
      
    }
    public static void main(String args[])
    {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        rec(n);

    }
}