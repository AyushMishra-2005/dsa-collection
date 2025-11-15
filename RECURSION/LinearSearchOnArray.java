/* Linear search on array */
public class LinearSearchOnArray {

    static int getIndex(int[] arr, int len, int target){
        if(len == 0){
            return -1;
        }
        int idx = getIndex(arr, len-1, target);
        if(idx != -1){
            return idx;
        }else{
            if(arr[len-1] == target){
                return len-1;
            }
            return -1;
        }
    }

    static void getAllIndex(int[] arr, int len, int target){
        if(len == 0){
            return;
        }
        getAllIndex(arr, len-1, target);
        
        if(arr[len-1] == target){
            System.out.println(len-1);
        }
    }
    

    static boolean search(int[] arr, int len, int target){
        if(len == 0){
            return false;
        }
        boolean x = search(arr, len-1, target);
        if(x == true){
            return true;
        }else{
            if(arr[len-1] == target){
                return true;
            }
            return false;
        }
    }
    public static void main(String[] args) {
        int[] arr = {12,14,12,1,3,34,12};
        System.out.println(search(arr, arr.length, 3));
        System.out.println(getIndex(arr, arr.length, 3));
        getAllIndex(arr, arr.length, 12);
    }
}




























