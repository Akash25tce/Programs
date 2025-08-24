class rotten{
    int r,c,d;
    public rotten(int r,int c,int d){
        this.r=r;
        this.c=c;
        this.d=d;
    }
}
class Solution {
    int[][] diff=new int[][]{{1,0},{0,1},{-1,0},{0,-1}};
    public int orangesRotting(int[][] grid) {
        Queue<rotten> q=new LinkedList<>();
        int r=grid.length;
        int c=grid[0].length;
        int orl=0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(grid[i][j]==1){
                    orl++;
                }
                else if(grid[i][j]==2){
                    q.add(new rotten(i,j,0));
                }
            }
        }
        int res=0;
        while(!q.isEmpty()){
            rotten rot=q.poll();
            res=Math.max(res,rot.d);
            if(rot.d>=1){
                orl--;
            }
            for(int i=0;i<4;i++){
                int ar=rot.r+diff[i][0];
                int ac=rot.c+diff[i][1];
                if(ar>=0 && ar<r && ac>=0 && ac<c &&grid[ar][ac]==1){
                    q.add(new rotten(ar,ac,(rot.d)+1));
                    grid[ar][ac]=0;
                }
            }
        }
        if(orl>0){
            return -1;
        }
        return res;
    }
}