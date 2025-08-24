//mylogic error 
class Solution {
    public int maxIncreasingCells(int[][] mat) {
        int R=mat.length;
        int C=mat[0].length;
        Map<Integer,List<List<Integer>>> map=new TreeMap<>();
        int dp[][]=new int[R][C];
        int rw[]=new int[R];
        int cl[]=new int[C];
        for(int row=0;row<R;row++)
        {
            for(int col=0;col<C;col++)
            {
                int tem=mat[row][col];
                List<Integer> num=new ArrayList<>(Arrays.asList(row,col));
                if(!map.containsKey(tem))
                {
                map.put(tem,new ArrayList<>());
                map.get(tem).add(num);
                }
                else
                map.get(tem).add(num);
            }
        }
        for(Map.Entry<Integer, List<List<Integer>>> entry:map.entrySet())
        {
            int leng=entry.getValue().size();
            int r1[]=new int[leng];
            int c1[]=new int[leng];
           int  i=0;
            for(List<Integer> l:entry.getValue())
            {
                 r1[i]=l.get(0);
                 c1[i]=l.get(1);
                 int r=l.get(0);
                 int c=l.get(1);
                if(dp[r][c]<rw[r])
                {
                    dp[r][c]=rw[r];
                }
                else if(dp[r][c]<cl[c])
                {
                    dp[r][c]=cl[c];
                }
                dp[r][c]+=1;
                i++;
            }
            for(int j=0;j<leng;i++)
            {
            rw[j]=dp[r1[j]][c1[j]];
            cl[j]=dp[r1[j]][c1[j]];
            }
        }
        //System.out.print(map);
        return dp[R-1][C-1];
    }
}