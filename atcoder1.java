//graph logic
import java.util.*;
class atcoder1
{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        Map <Integer,List<Integer>> map=new HashMap<>();
        int N=sc.nextInt();
        for(int Node=1;Node<=N;Node++)
        {
            List<Integer> list=new ArrayList<>();
            list.add(Node);
            map.put(Node,list);
        }
        int remctr=0;
        int E=sc.nextInt();
        for(int ctr=0;ctr<E;ctr++)
        {
            int src=sc.nextInt();
            int des=sc.nextInt();
            if(map.get(src).contains(des))
            {
                remctr++;
            }
            else
            {
                 map.get(src).add(des);
                 map.get(des).add(src);
            }
            System.out.print(remctr);
        }
    }
}

