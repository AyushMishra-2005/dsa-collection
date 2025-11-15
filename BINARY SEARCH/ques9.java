public class ques9 {
    public static void findPeek(int[] arr){
        int st = 0;
        int end = arr.length - 1;
        int ans = -1;
        while(st<=end){
            int mid = (st + end)/2;
            System.out.println(mid);
            if(arr[mid]<arr[mid+1]){
                ans = mid + 1;
                st = mid + 1;
            }else if(arr[mid]>=arr[mid+1]){
                end = mid - 1;
            }
        }
        System.out.println(arr[ans]);
    }
    public static void main(String[] args) {
        int[] arr = {1,3,5,8,6,4,2,0};
        findPeek(arr);
        
        






    }
}

















































