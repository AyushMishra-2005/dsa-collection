package TRIES_PROBLEM;

public class PrefixProblem {
    static class Node{
        Node children[] = new Node[26];
        boolean eow = false;
        int frequency = 1;

        public Node(){
            for(int i = 0; i<26; i++){
                children[i] = null;
            }
        }
    }

    static Node root = new Node();

    static void insert(String word){
        Node node = root;
        for(int i = 0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if(node.children[idx] == null){
                node.children[idx] = new Node();
            }else{
                node.children[idx].frequency++;
            }
            node = node.children[idx];
        }
        node.eow = true;
        root.frequency = -1;
    }

    static boolean search(String word){
        Node node = root;
        for(int i = 0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if(node.children[idx] == null){
                return false;
            }
            System.out.println(node.frequency);
            node = node.children[idx];
            
        }
        System.out.println(node.frequency);
        if(node.eow == false){
            return false;
        }
        return true;
    }



    static String[] prefix_problem_Iteratively(String[] words){

        for(int j = 0; j<words.length; j++){
            Node node = root;
            String ans = "";
            for(int i = 0; i<words[j].length(); i++){

                int idx = words[j].charAt(i) - 'a';

                if(node.children[idx].frequency > 1){
                    ans += words[j].charAt(i);
                }

                if(node.children[idx].frequency == 1){
                    ans += words[j].charAt(i);
                    break;
                }

                node = node.children[idx];
            }
            words[j] = ans;
        }
        return words;
    }



    static void prefix_problem_Recursively(String[] arr){
        helper(root,"");
    }
    private static void helper(Node root, String ans){
        if(root == null){
            return;
        }

        if(root.frequency == 1){
            System.out.println(ans);
            return;
        }

        for(int i = 0; i<root.children.length; i++){
            if(root.children[i] != null){
                helper(root.children[i] , ans+((char)(i+'a')));
            }
        }
    }



    public static void main(String[] args) {
        String arr[] = {"zebra","dog","duck","dove"};
        for(int i = 0; i<arr.length; i++){
            insert(arr[i]);
        }
        
        prefix_problem_Recursively(arr);

        arr = prefix_problem_Iteratively(arr);
        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}





































