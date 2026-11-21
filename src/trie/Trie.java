package trie;

public class Trie {
    TrieNode root;

    public Trie(){
        root = new TrieNode();
    }

    public void insert(String word){
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            if(null == curr.children[ch]){
                curr.children[ch] = new TrieNode();
            }
            curr = curr.children[ch];
        }
        curr.isEndOfWord = true;
    }

    public boolean search(String word){
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            if(null == curr.children[ch]){
                return false;
            }
            curr = curr.children[ch];
        }
        return curr.isEndOfWord;
    }

    public boolean isPrefix(String word){
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            if(null == curr.children[ch]){
                return false;
            }
            curr = curr.children[ch];
        }
      return true;
    }

    public void deletekey(String key){
        deletekey(root,key,0);
    }

    public TrieNode deletekey(TrieNode head, String key,int i){
        if(null == head){return head;}
        if(i == key.length()){
            head.isEndOfWord = false;
            if(isEmpty(head)){
                head = null;
            }
            return head;
        }
        int index = key.charAt(i);
        head.children[index] = deletekey(head.children[index],key,i+1);
        if(isEmpty(head) && !head.isEndOfWord){
            head = null;
        }
        return head;
    }

    public boolean isEmpty(TrieNode head){
        for(TrieNode child : head.children){
            if(child != null){
                return false;
            }
        }
        return true;
    }
}
