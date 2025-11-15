public class FibonacciSeries {
    public static int getValues(int n){
        if(n < 2){
            return n;
        }
        int val = getValues(n-1) + getValues(n-2);
        return val;
    }
    public static void main(String[] args) {
        for(int i = 0; i<10; i++){
            System.out.println(getValues(i));
        }
    }
}





































