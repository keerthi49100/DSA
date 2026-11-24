package trie;

import java.util.ArrayList;
import java.util.List;

public class WordSearch{
    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = buildDictionary(words);
        List<String> result = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(board,i,j,root,result);
            }
        }
        return result;
    }
    public void dfs(char[][] board, int row, int col, TrieNode root, List<String> result){
        if(!isSafe(board,row,col,root)){return;}
        char ch = board[row][col];
        board[row][col] = '$';
        if(root.children[ch-'a'].isEndOfWord && !root.children[ch-'a'].isFound){
            root.children[ch-'a'].isFound = true;
            result.add(root.children[ch-'a'].word);
        }
        dfs(board,row+1,col,root.children[ch-'a'],result);
        dfs(board,row,col+1,root.children[ch-'a'],result);
        dfs(board,row-1,col,root.children[ch-'a'],result);
        dfs(board,row,col-1,root.children[ch-'a'],result);
        board[row][col] = ch;
    }
    public boolean isSafe(char[][] board, int row, int col, TrieNode root){
        return row >= 0 && row < board.length && col >= 0 && col < board[0].length && board[row][col] != '$' && root.children[board[row][col]-'a'] != null;
    }
    public TrieNode buildDictionary(String[] words){
        TrieNode root = new TrieNode();
        for(String word : words){
            TrieNode curr = root;
            for(char ch : word.toCharArray()){
                if(curr.children[ch-'a'] == null){
                    curr.children[ch-'a'] = new TrieNode();
                }
                curr = curr.children[ch-'a'];
            }
            curr.isEndOfWord = true;
            curr.word = word;
        }
        return root;
    }
}
