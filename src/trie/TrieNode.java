package trie;

public class TrieNode {
    TrieNode[] children;
    boolean isEndOfWord;
    TrieNode(){
        children = new TrieNode[256];
        isEndOfWord = false;
    }
}
