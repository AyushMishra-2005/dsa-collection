public class ques5 {
    public static void find(int[] arr, int target){
        int st = 0;
        int end = arr.length - 1;
        int ans = -1;
        while(st<=end){
            int mid = st + (end - st)/2;
            if(target == arr[mid]){
                ans = mid;
                break;
            }
            else if(arr[mid]<arr[end]){  // array form mid to end is sorted
                if(target>=arr[mid] && target<=arr[end]){
                    st = mid+1;
                }else{
                    end = mid - 1; 
                }
            }else if(arr[mid]>=arr[end]){  // array form start to mid is sorted
                if(target>=arr[st] && target<=arr[mid]){
                    end = mid - 1;
                }else{
                    st = mid + 1;
                }
            }
        }
        System.out.println(ans);
    }
    public static void main(String[] args) {
        int[] arr = {3,5,1};
        find(arr, 1);
    }
}








































