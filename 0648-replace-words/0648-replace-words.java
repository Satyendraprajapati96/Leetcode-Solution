import java.util.*;

class Solution {
    // Trie node structure
    static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isEnd = false;
    }
    
    // Insert a word into the Trie
    private void insert(TrieNode root, String word) {
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            node.children.computeIfAbsent(ch, k -> new TrieNode());
            node = node.children.get(ch);
        }
        node.isEnd = true;
    }
    
    // Find the shortest root for a word
    private String findRoot(TrieNode root, String word) {
        TrieNode node = root;
        StringBuilder prefix = new StringBuilder();
        
        for (char ch : word.toCharArray()) {
            if (!node.children.containsKey(ch)) {
                return word; // No root found
            }
            node = node.children.get(ch);
            prefix.append(ch);
            
            if (node.isEnd) {
                return prefix.toString(); // Found shortest root
            }
        }
        
        return word; // No root found
    }
    
    // Main function to replace words
    public String replaceWords(List<String> dictionary, String sentence) {
        // Build the Trie
        TrieNode root = new TrieNode();
        for (String word : dictionary) {
            insert(root, word);
        }
        
        // Replace words in the sentence
        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();
        
        for (String word : words) {
            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(findRoot(root, word));
        }
        
        return result.toString();
    }
}