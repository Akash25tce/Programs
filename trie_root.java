import java.util.*;

class Trie {
    String word;
    Trie[] chars = new Trie[26];
}

public class trie_root {

    public static void build(String word, Trie root, int idx) {
        if (idx == word.length()) {
            root.word = word;
            return;
        }

        int charIdx = word.charAt(idx) - 'a';
        Trie curr = root.chars[charIdx];

        if (curr == null) {
            curr = new Trie();
            root.chars[charIdx] = curr;
        }

        build(word, curr, idx + 1);
    }

    public static void print(Trie t) {
        if (t.word != null)
            System.out.println(t.word); 

        for (int idx = 0; idx < 26; idx++) {
            if (t.chars[idx] != null) {
                print(t.chars[idx]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        sc.nextLine();
        Trie root = new Trie();

        for (int i = 0; i < N; i++) {
            String word = sc.nextLine();
            build(word, root, 0);
        }

        print(root); 
    }
}
