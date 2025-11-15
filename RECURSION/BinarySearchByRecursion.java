public class BinarySearchByRecursion {
    static int find(int[] arr, int target, int st, int end){
        int mid = (st+end)/2;
        if(st>end){
            return -1;
        }else{
            if(arr[mid] == target){
                return mid;
            }
            else if(arr[mid] < target){
                return find(arr, target, mid+1, end);
            }else{
                return find(arr, target, st, mid-1);
            }
        } 
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        System.out.println(find(arr, 4, 0, arr.length-1));
    }
}



























































