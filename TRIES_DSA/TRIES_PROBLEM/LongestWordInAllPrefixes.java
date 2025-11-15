package TRIES_PROBLEM;

class MyTrie{
    private class Node{
        Node[] children = new Node[26];
        boolean eow = false;

        public Node(){
            for(int i = 0; i<children.length; i++){
                children[i] = null;
            }
        }
    }

    private Node root = new Node();

    public void insert(String word){
        Node node = root;
        for(int i = 0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if(node.children[idx] == null){
                node.children[idx] = new Node();
            }
            node = node.children[idx];
        }
        node.eow = true;
    }

    public boolean search(String word){
        Node node = root;
        for(int i = 0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if(node.children[idx] == null){
                return false;
            }
            node = node.children[idx];
        }
        return node.eow == true;
    }

    private String finAns = "";
    public void Longest_Word_In_All_Prefixes(){
        StringBuilder st = new StringBuilder();
        helper(root, st);
        System.out.println(finAns);
    }
    private void helper(Node node,StringBuilder ans){
        if(node == null){
            return;
        }

        for(int i = 0; i<26; i++){
            if(node.children[i] != null && node.children[i].eow == true){
                ans.append((char)(i+'a'));
                if(ans.length() > finAns.length()){
                    finAns = ans.toString(); 
                }
                helper(node.children[i], ans);
                ans.deleteCharAt(ans.length() - 1);
            }
        }
    }
    
}
public class LongestWordInAllPrefixes {
    public static void main(String[] args){
        MyTrie trie = new MyTrie();
        
        String[] arr = {"a","banana","app","appl","ap","apply","apple"};
        for(int i = 0; i<arr.length; i++){
            trie.insert(arr[i]);
        }
        
        trie.Longest_Word_In_All_Prefixes();
    }
}













































