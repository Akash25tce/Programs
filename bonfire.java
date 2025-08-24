import java.util.*;
class bonfire{
    private static int check(Set<int[]> set,int X,int Y,int A,int B)
    {
        int temp1=A-X;
        int temp2=B-Y;
        for(int a[]:set)
        {
            if(temp1==a[0] && temp2==a[1])
            {
                return 1;
            }
        }
        return 0;
    }
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int X=sc.nextInt();
        int Y=sc.nextInt();
        sc.nextLine();
        String str=sc.nextLine();
        StringBuilder sb=new StringBuilder();
        int x,y;
        Set<int[]> set=new HashSet<>();
        set.add(new int[]{0,0});
        int pos[]=new int[]{0,0};
        for(int i=0;i<N;i++)
        {
            char ch=str.charAt(i);
            if(ch=='N')
            {
                x=pos[0]-1;
                y=pos[1];
                pos[0]=x;
                pos[1]=y;
                set.add(new int[]{x,y});
                sb.append(check(set,X,Y,x,y));
            }
            else if(ch=='S')
            {
                x=pos[0]+1;
                y=pos[1];
                pos[0]=x;
                pos[1]=y;
                set.add(new int[]{x,y});
                sb.append(check(set,X,Y,x,y));

            }
            else if(ch=='E')
            {
                x=pos[0];
                y=pos[1]+1;
                pos[0]=x;
                pos[1]=y;
                set.add(new int[]{x,y});
                sb.append(check(set,X,Y,x,y));
            }
            else if(ch=='W')
            {
                x=pos[0];
                y=pos[1]-1;
                pos[0]=x;
                pos[1]=y;
                set.add(new int[]{x,y});
                sb.append(check(set,X,Y,x,y));
            }
        }
        System.out.println(sb.toString());
    }
}