public class pattern1 {
    static void pat1(int r, int c){
        if(r == 4){
            return;
        }
        if(c>r){
            System.out.print("*");
            pat1(r, c-1);
        }else{
            System.out.println("");
            pat1(r+1, 4);
        }
    }

    static void pat2(int r, int c){
        if(r == 4){
            return;
        }
        if(c>r){
            System.out.print("*");
            pat1(r, c-1);
        }else{
            System.out.println("");
            pat1(r+1, 4);
        }
    }
    public static void main(String[] args) {
        pat1(0, 4);
        pat2(0, 4);
    }
}






































