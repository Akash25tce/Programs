import java.util.*;
class cntmovedfs
{
    
    static int move[][]=new int[][]{{0,1},{1,0},{-1,0},{0,-1}};
    private static int dfs(char ch[][],int row,int col,int R,int C,int K,int curr,boolean visited[][])
    {
        int cnt=0;
        if(curr==K)
        {
            return 1;
        }
        visited[row][col]=true;
        for(int index=0;index<4;index++)
        {
            int adjR=row+move[index][0];
            int adjC=row+move[index][1];
            if(adjR>=0 && adjR<R && adjC>=0 && adjC<C && ch[adjR][adjC]=='.' && !visited[adjR][adjC])
            {
                cnt+=dfs(ch,adjR,adjC,R,C,K,curr+1,visited);
            }
        }
        visited[row][col]=false;
        return cnt;
    }
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        int R=sc.nextInt();
        int C=sc.nextInt();
        int K=sc.nextInt();
        sc.nextLine();
        char ch[][]=new char[R][C];
        int tcnt=0;
        for (int i = 0; i < R; i++) 
        {
            ch[i] = sc.nextLine().toCharArray();
        }
        for(int row=0;row<R;row++)
        {
            for(int col=0;col<C;col++)
            {
                if(ch[row][col]=='.')
                {
                boolean visited[][]=new boolean[R][C]; 
                tcnt+=dfs(ch,row,col,R,C,K,1,visited);
                }
            }
        }
        System.out.println(tcnt);
    }
}