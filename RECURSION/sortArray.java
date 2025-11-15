/* Normal sorting technique/ Bubble sort using recursion */
public class sortArray {
    // method 1
    static int[] sortedArray(int[] arr, int len, int i){
        if(len == 0){
            return arr;
        }
        arr = sortedArray(arr, len-1, i);
        while(i<len){
            if(arr[i]<arr[len-1]){
                int temp = arr[len-1];
                arr[len-1] = arr[i];
                arr[i] = temp;
            }
            i++;
        }
        return arr;
    }

    // method 2
    static int[] sortedArray1(int[] arr,int r, int c){
        if(r == 0){
            return arr;
        }
        if(c<r){
            if(arr[c]>arr[c+1]){
                int temp = arr[c];
                arr[c] = arr[c+1];
                arr[c+1] = temp;
            }
            return sortedArray1(arr, r, c+1);
        }else{
            return sortedArray1(arr, r-1, 0);
        }
    }
    public static void main(String[] args) {
        int[] arr = {12,5,2,6,1,8,13,8};

        // arr = sortedArray(arr, arr.length, 0);
        // for(int i = 0; i<arr.length; i++){
        //     System.out.println(arr[i]);
        // }

        arr = sortedArray1(arr, arr.length-1, 0);
        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}























































