/*Printing different permutation so a string*/

public class StringPermutations {
    public static void printPermutations(String str, String ans){
        if(str.length() == 0){
            System.out.println(ans);
            return;
        }
        for(int i = 0; i<str.length(); i++){
            String ch = ""+str.charAt(i);
            String left = str.substring(0,i);
            String right = str.substring(i+1);
            String tot = left+right;
            printPermutations(tot, ans+ch);
        }
    }
    public static void main(String[] args){
        printPermutations("abc","");
    }
}

































