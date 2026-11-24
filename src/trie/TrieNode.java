package trie;

public class TrieNode {
    TrieNode[] children;
    boolean isEndOfWord, isFound;
    String word;
    TrieNode(){
        children = new TrieNode[26];
        isEndOfWord = false;
        isFound = false;
    }
}
