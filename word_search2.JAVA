// USING LIST TIME LIMT EXCEEDED USE TRIES CONCEPT

class Solution {
   static int move[][]=new int[][]{{0,1},{1,0},{0,-1},{-1,0}};
   static List<Integer>list=new ArrayList<>();
    List<String>res=new ArrayList<>();
    public static boolean checkLet(char ch,String[]words)
    {
        list.clear();
        int cnt=0;
        boolean bool=false;
        for(String word:words)
        {
            if(word.charAt(0)==ch)
            {
                list.add(cnt);
                bool=true;
            }
            cnt++;
        }
    return bool;
    }
    public static boolean dfs(char[][]board,int R,int C,int row,int col,String word,int chidx,boolean[][] visited)
    {
        if(chidx==word.length())
        return true;

        for(int index=0;index<4;index++)
        {
        int adjR=row+move[index][0];
        int adjC=col+move[index][1];
        if(adjR>=0 && adjR<R && adjC>=0 && adjC<C && !visited[adjR][adjC] && board[adjR][adjC]==word.charAt(chidx))
        {
            visited[adjR][adjC]=true;
            if(dfs(board,R,C,adjR,adjC,word,chidx+1,visited))
            return true;
            visited[adjR][adjC]=false;
        }

        }
        return false;
    }
   
    public List<String> findWords(char[][] board, String[] words) {
        int R=board.length;
        int C=board[0].length;
       
        for(int idx1=0;idx1<R;idx1++)
        {
            for(int idx2=0;idx2<C;idx2++)
            {
                if(checkLet(board[idx1][idx2],words))
                {
                for(int id:list)
                {
                 boolean visited[][]=new boolean[R][C];
                visited[idx1][idx2]=true;
                if(dfs(board,R,C,idx1,idx2,words[id],1,visited)&&!res.contains(words[id]))
                res.add(words[id]);
                visited[idx1][idx2]=false;
                }
                
                }
            }
        }
        return res;
    }
}

//using tries
class Trie
{
    String word;
    Trie chars[]=new Trie[26];
}

class Solution {

    static int move[][]=new int[][]{{0,1},{1,0},{0,-1},{-1,0}};
    static List<String>res=new ArrayList<>();

    public static boolean dfs(char[][]board,int R,int C,int row,int col,Trie root,boolean[][] visited)
    {
        if(root.word!=null)
        {
        res.add(root.word);
        root.word=null;
        }

        for(int index=0;index<4;index++)
        {
        int adjR=row+move[index][0];
        int adjC=col+move[index][1];
        
        if(adjR>=0 && adjR<R && adjC>=0 && adjC<C && !visited[adjR][adjC])
        {
            Trie curr=root.chars[board[adjR][adjC]-'a'];
            if(curr!=null)
            {
            visited[adjR][adjC]=true;
            dfs(board,R,C,adjR,adjC,curr,visited);
            visited[adjR][adjC]=false;
            }
        }

        }
        return false;
    }
    public void buildTrie(String wrd,Trie root,int idx)
    {
        if(wrd.length()==idx)
        {
            root.word=wrd;
            return;
        }
        Trie curr=root.chars[wrd.charAt(idx)-'a'];
        if(curr==null)
        {
            curr=new Trie();
            root.chars[wrd.charAt(idx)-'a']=curr;
        }
        buildTrie(wrd,curr,idx+1);
    }
    public List<String> findWords(char[][] board, String[] words) {
        res=new ArrayList<>();
        int R=board.length;
        int C=board[0].length;

        Trie root=new Trie();

        for(String wrd:words)
        {
           buildTrie(wrd,root,0);
        }
       
        for(int idx1=0;idx1<R;idx1++)
        {
            for(int idx2=0;idx2<C;idx2++)
            {
                if(root.chars[board[idx1][idx2]-'a']!=null)
                {
                boolean visited[][]=new boolean[R][C];
                visited[idx1][idx2]=true;
                dfs(board,R,C,idx1,idx2,root.chars[board[idx1][idx2]-'a'],visited);
                
                visited[idx1][idx2]=false;
                }
                
                
            }
        }
        return res;
    }
}