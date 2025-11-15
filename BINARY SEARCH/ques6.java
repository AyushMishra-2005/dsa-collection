

public class ques6 {
    public static void findElement(int[] arr, int target){
        int st = 0;
        int end = arr.length - 1;
        int ans = -1;
        while(st<=end){
            int mid = st+(end - st)/2;
            
            if(arr[mid] == target){
                ans = mid;
                break;
            }
            if(arr[st]==arr[mid] && arr[mid]==arr[end]){
                st++;
                end--; 
            }
            else if(arr[mid]<=arr[end]){
                if(target>arr[mid] && target<=arr[end]){
                    st = mid + 1;
                }else{
                    end = mid - 1;
                }
            }
            else{
                if(target>=arr[mid] && target<arr[end]){
                    end = mid - 1;
                }else{
                    st = mid + 1;
                }
            }
        }   
        System.out.println(ans);
        
    }
    public static void main(String[] args) {
        int[] arr = {3,3,3,4,4,5,5,5,6,1,1,2};
        findElement(arr, 4);
    }
}










































