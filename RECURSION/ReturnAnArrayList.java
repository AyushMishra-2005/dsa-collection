/* Copying all elements of the array to a ArrayList using Recursion */

// import java.util.ArrayList;
// public class ReturnAnArrayList {
//     static ArrayList<Integer> getList(int[] arr, int len, ArrayList<Integer> list){
//         if(len == 0){
//             return list;
//         }
//         getList(arr, len-1, list);
//         list.add(arr[len-1]);
//         return list;
//     }
//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();
//         System.out.println(list);
//         int[] arr = {1,2,3,4,5};
//         list = getList(arr, arr.length, list);
//         System.out.println(list);
//     }
// }







/* Return all index of a given element present in an array */
// import java.util.ArrayList;
// public class ReturnAnArrayList{
//     static ArrayList<Integer> getList(int[] arr, int len , int target, ArrayList<Integer> list){
//         if(len == 0){
//             return list;
//         }
//         getList(arr, len-1, target, list);
//         if(arr[len-1] == target){
//             list.add(len-1);
//         }
//         return list;
//     }
//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();
//         int[] arr = {1,2,7,3,2,4,2,3};
//         list = getList(arr, arr.length, 2, list);
//         System.out.println(list);
//     }
// }










import java.util.ArrayList;
public class ReturnAnArrayList{
    static ArrayList<Integer> getList(int[] arr, int len , int target){
        ArrayList<Integer> list = new ArrayList<>();
        if(len == 0){
            return list;
        }
        list = getList(arr, len-1, target);
        if(arr[len-1] == target){
            list.add(len-1);
        }
        return list;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int[] arr = {1,2,7,3,2,4,2,3};
        list = getList(arr, arr.length, 2);
        System.out.println(list);
    }
}





































