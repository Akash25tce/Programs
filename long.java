//longest increasing path in a matrix 329
class long {
    int [][] diff=new int[][]{{(1,0),(0,1),(-1,0),(0,-1)}};
    int res=0;
    private void findmax(int R,int C,int [][] matrix,int [][] dp,int row,int col)
    {
        if(dp[row][col]!=0)
        {
            return;
        }
        int maxim=0;
        for(int index=0;index<4;index++)
        { 
            int adjR=row+diff[index][0];
            int adjC=col+diff[index][1];
            if(adjR>=0 && adjR<R && adjC>=0 && adjC<C && matrix[adjR][adjC]>matrix[row][col])
            {
                findmax(R,C,matrix,dp,adjR,adjC);
                maxim=Math.max(maxim,dp[adjR][adjC]);
            }
        }
        maxim++;
        dp[row][col]=maxim;
        res=Math.max(maxim,res);

        
    }
    public int longestIncreasingPath(int[][] matrix) {
        int R=matrix.length;
        int C=matrix[0].length;
        int [][]dp=new int[R][C];
        
        for(int row=0;row<R;row++)
        {
            for(int col=0;col<C;col++)
            {
                findmax(R,C,matrix,dp,row,col);
            }
        }
        return res;
    }
    
}