package TRIES_CONCEPT;

public class CreatingNode{
    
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

    public static void main(String[] args) {
        // String words[] = {"the","a","there","their","any","thee"};
    }
}




































