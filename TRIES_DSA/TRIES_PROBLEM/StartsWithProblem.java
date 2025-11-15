package TRIES_PROBLEM;

public class StartsWithProblem {
    static class Node{
        Node[] children = new Node[26];
        boolean eow;

        public Node(){
            for(int i = 0; i<children.length; i++){
                children[i] = null;
            }
        }
    }

    static Node root = new Node();

    public static void insert(String word){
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

    public static boolean search(String word){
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

    public static boolean Starts_With_Prefix(String word){
        Node node = root;
        for(int i = 0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if(node.children[idx] == null){
                return false;
            }
            node = node.children[idx];
        }
        return true;
    }

    public static void main(String[] args) {
        String[] st = {"apple","app","mango","man","woman"};
        for(int i = 0; i<st.length; i++){
            insert(st[i]);
        }

        System.out.println(Starts_With_Prefix("ma"));

    }
}






































