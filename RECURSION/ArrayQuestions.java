/* Check if array is sorted or not */
public class ArrayQuestions {
    static boolean checkSort(int[] arr, int len){
        System.out.println("*");
        if(len == 0){
            return false;
        }
        if(len-1 == 0){
            return true;
        }
        boolean x = checkSort(arr, len-1);
        if(arr[len-2]<=arr[len-1]){
            return x && true;
        }else{
            return x && false;
        }

    }
    public static void main(String[] args) {
        int[] arr= {1,2,3,4};
        System.out.println(checkSort(arr, arr.length));
    }
}
































































