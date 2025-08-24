import java.util.*;
class Trie{
    String word;
    Trie chars[]=new Trie[26];
}
class trie_rootN
{
    public static void build(String wrd,Trie root,int idx)
    {
        if(idx==wrd.length())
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
        build(wrd,curr,idx+1);
    }
    public static void print(Trie t)
    {
        if(t.word!=null)
        {
            System.out.println(t.word);
        }

        for(int idx=0;idx<26;idx++)
        {
            if(t.chars[idx]!=null)
            print(t.chars[idx]);
        }
    }
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        sc.nextLine();
        Trie root=new Trie();
        for(int idx=0;idx<N;idx++)
        {
            String wrd=sc.nextLine();
            build(wrd,root,0);
        }
        print(root);
    }
}