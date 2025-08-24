//code not worked
class Solution {
    int diff[][]=new int[][]{{-1,0},{1,0},{0,1},{0,-1}};
    int cnt=0;
    int max=0;
    private void findland(int R, int C,int row,int col,char [][] grid)
    {
        max=0;
        if(grid[row][col]=='0')
        {
            return;
        }
        for(int i=0;i<4;i++)
        {
        int adjR=row+diff[i][0];
        int adjC=col+diff[i][1];
        if(grid[row][col]=='1')
        {
            grid[row][col]='0';
            max=1;
            if(adjR>=0 && adjR<R && adjC>=0 && adjC<C && grid[adjR][adjC]=='1' )
            {
                findland(R,C,adjR,adjC,grid);
            }
           
        }
        }
        
      

    }
public int numIslands(char[][] grid) 
{
        int R=grid.length;
        int C=grid[0].length;
       // int visited[][] =new int[R][C];
        for(int row=0;row<R;row++)
        {
            for(int col=0;col<C;col++)
            {
            findland(R,C,row,col,grid);
            cnt+=max;
            }
        }
        return cnt;
}
}
