/* Searching a word in a Trie */

package TRIES_CONCEPT;

public class SearchInTries {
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

            int index = word.charAt(level) - 'a';

            if(curr.children[index] == null){
                curr.children[index] = new Node();
            }

            curr = curr.children[index];
        }

        curr.eow = true;
    }

    static boolean search(String word){
        Node curr = root;
        for(int level = 0; level<word.length(); level++){
            int index = word.charAt(level) - 'a';
            if(curr.children[index] == null){
                return false;
            }
            curr = curr.children[index];
        }
        
        return curr.eow == true;
    }

    public static void main(String[] args) {
        String words[] = {"the","a","there","their","any","thee"};
        
        // Inserting elements to Trie
        for(int i = 0; i<words.length; i++){
            insert(words[i]);
        }

        // Searching for word in Trie
        System.out.println(search("their"));
        
    }
}













































