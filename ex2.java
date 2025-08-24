//tail recursion 
import java.util.*;
class ex2
{
    static void rec(int n)
    {
         if(n==0)
            {
               return;
            }
                System.out.print(n);
                rec(n-1);
            

    }
    public static void main(String args[])
    {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        rec(n);

    }
}