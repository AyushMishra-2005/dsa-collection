/* Linear Search on a given sorted array , time complexcity is o(n)*/

public class LinearSearch{
    public static boolean search(int[] arr, int target){
        boolean bol = false;
        for(int i = 0; i<arr.length; i++){
            if(target == arr[i]){
                bol = true;
                break;
            }
        }
        return bol;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        System.out.println(search(arr, 3));
    }
}


























































