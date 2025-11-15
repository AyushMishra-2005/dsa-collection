// public class Factorial {
//     static int findFactorial(int n){
//         if(n == 1){
//             return n;
//         }
//         int mul = findFactorial(n-1)*n;
//         return mul;
//     }
//     public static void main(String[] args) {
//         System.out.println(findFactorial(5));
//     }
// }





/* Sum till n */

// public class Factorial {
//     static int findSum(int n){
//         if(n == 1){
//             return n;
//         }
//         int sum = findSum(n-1)+n;
//         return sum;
//     }
//     public static void main(String[] args) {
//         System.out.println(findSum(5));
//     }
// }







/* Sum of the digits of a given number n */

// public class Factorial{
//     static int findSumOfDigits(int n){
//         if(n == 0){
//             return n;
//         }
//         int sum = findSumOfDigits(n/10) + (n%10);
//         return sum;
//     }
//     public static void main(String[] args) {
//         System.out.println(findSumOfDigits(8932));
//     }
// }









/* Product of the digits of a given number n */

// public class Factorial{
//     static int FindPoduct(int n){
//         if(n == 0){
//             return 1;
//         }
//         int prod = FindPoduct(n/10) * (n%10);
//         return prod;
//     }
//     public static void main(String[] args) {
//         System.out.println(FindPoduct(12345));
//     }
// }




/* Checking reversing a string */
// public class Factorial{
//     static int i = 0;
//     static String pallindrom(String x){
//         if(x.length()-1 == 0){
//             return ""+x.charAt(0);
//         }
//         String l = pallindrom(x.substring(1) )+ x.charAt(0);
//         return l;
         
        
//     }
//     public static void main(String[] args) {
//         System.out.println(pallindrom("AyuyAa"));
//     }
// }






/* Reversing a number */

// public class Factorial {
//     static int i = 0;
//     static int reverse(int n,int l){
//         if(n<10){
//             return n;
//         }
//         int x = n%10;
//         int ans = (int)(x*Math.pow(10, l-1)) + reverse(n/10, l-1);
//         return ans;
//     }
//     public static void main(String[] args) {
//         int l = 12347;
//         String x = ""+l;
//         System.out.println(reverse(l, x.length()));
//     }
// } 





/* check pallindrom */

// public class Factorial{
//     static String find(String x){
//         if(x.length()-1 == 0){
//             return ""+x.charAt(0);
//         }
//         String ans = x.charAt(x.length()-1)+find(x.substring(0,x.length()-1));
//         return ans;
//     }
//     public static void main(String[] args) {
//         String x = "AyuyA";
//         if(find(x).equals(x)){
//             System.out.println("Pallindrom");
//         }else{
//             System.out.println("Not pallindrom");
//         }
//     }
// }







/* Count zeros */
// public class Factorial{
//     static int find(int n){
//         if(n == 0){
//             return 0;
//         }
//         int count = find(n/10);
//         if(n%10 == 0){
//             count++;
//         }
//         return count;
//     }
//     public static void main(String[] args) {
//         System.out.println(find(201102));
//     }
// }







/* Count the number of steps to make a number 0*/
public class Factorial {
    static int count = 0;
    static int count(int n){
        if(n == 0){
            return count;
        }
        count ++;
        if(n % 2 == 0){
            return count(n/2);
        }else{
            return count(n-1);
        }
        
    }
    public static void main(String[] args) {
        System.out.println(count(8));
    }
}





























