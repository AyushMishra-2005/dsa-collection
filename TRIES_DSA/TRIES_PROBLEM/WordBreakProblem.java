package TRIES_PROBLEM;

public class WordBreakProblem {
    static class Node{
        Node children[] = new Node[26];
        boolean eow = false;

        public Node(){
            for(int i = 0; i<26; i++){
                children[i] = null;
            }
        }
    }

    static Node root = new Node();

    static void insert(String word){
        Node curr = root;
        for(int level = 0; level<word.length(); level++){
            int idx = word.charAt(level)-'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    static boolean search(String word){
        Node curr = root;
        for(int level = 0; level<word.length(); level++){
            int idx = word.charAt(level)-'a';
            if(curr.children[idx] == null){
                return false;
            }
            curr = curr.children[idx];
        }
        return curr.eow == true;
    }

    static boolean WordBreakProblemm(String[] arr, String key){
        for(int i = 0; i<arr.length; i++){
            insert(arr[i]);
        }
        return helper(key);

    }

    private static boolean helper(String key){
        System.out.println("*");
        if(key.length() == 0){
            return true;
        }
        for(int i = 0; i<key.length(); i++){
            String left = key.substring(0, i+1);
            if(search(left) == true && helper(key.substring(i+1))){
                return true;
            }
        }

        return false;
    }



    public static void main(String[] args) {
        String words[] = {"i","like","sam","samsung","mobile","ice"};
        System.out.println(WordBreakProblemm(words, "ilikesamsung"));
    }
}













































