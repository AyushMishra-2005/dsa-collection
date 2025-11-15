package TRIES_PROBLEM;

public class countUniqueStrings {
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
    static int count = 1;

    static void insert(String word){
        Node curr = root;
        for(int level = 0; level<word.length(); level++){
            int idx = word.charAt(level)-'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
                count++;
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


    // Counting the number of unique substrings
    static void count_Unique_Strings(String st){
        for(int i = 0; i<st.length(); i++){
            String l = st.substring(i);
            insert(l);
        }

        System.out.println("The number of the unique substrings are: "+count);
    }



    // Displaying unique substrings
    static void print_Unique_Strings(){
        helper(root, "");
    }
    private static void helper(Node node, String ans){
        if(node == null){
            return;
        }
        System.out.println(ans);
        for(int i = 0; i<node.children.length; i++){
            System.out.println("*");
            if(node.children[i] != null){
                helper(node.children[i], ans+((char)(i+'a')));
            }
        }
    }

    public static void main(String[] args) {
        String st = "ababa";
        count_Unique_Strings(st);
        print_Unique_Strings();
    }
}














































