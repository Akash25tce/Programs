class Solution {
    static int move[][]=new int[][]{{0,1},{0,-1},{1,0},{-1,0}};
    public static boolean dfs(char[][]board,int R,int C,String word,int i,int row,int col,boolean visited[][])
    {
        if(i==word.length())
        return true;
        for(int ind=0;ind<4;ind++)
        {
            int adjR=row+move[ind][0];
            int adjC=col+move[ind][1];
            if(adjR>=0 && adjR<R && adjC>=0 && adjC<C && board[adjR][adjC]==word.charAt(i) && !visited[adjR][adjC])
            {
                visited[adjR][adjC] = true;
                if (dfs(board, R, C, word, i + 1, adjR, adjC, visited))
                    return true;
                visited[adjR][adjC] = false;
            }
        }
        return false;
    } 
    public boolean exist(char[][] board, String word) {
        int len1=board.length;
        int len2=board[0].length;
        boolean visited[][]=new boolean[len1][len2];
        for(int index=0;index<len1;index++)
        {
            for(int ind=0;ind<len2;ind++)
            {
                if(board[index][ind]==word.charAt(0))
                {
                   visited[index][ind] = true;
                    if (dfs(board, len1, len2, word, 1, index, ind, visited))
                       return true;
                     visited[index][ind] = false;
                }
            }
        }
        return false;
    }
}