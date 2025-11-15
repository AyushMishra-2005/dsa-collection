public class selectionSort {
    static int[] sort(int[] arr,int r , int c){
        if(r == 0){
            return arr;
        }
        if(c<r){
            if(arr[r]<arr[c]){
                int temp = arr[r];
                arr[r] = arr[c];
                arr[c] = temp;
            }
            return sort(arr,r, c+1);
        }else{
            return sort(arr,r-1, 0);
        }

    }
    public static void main(String[] args) {
        int[] arr = {12,3,2,5,7,10};
        arr = sort(arr, arr.length-1, 0);
        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}













































