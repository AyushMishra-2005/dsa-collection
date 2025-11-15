package Practice;
// Quick Sort

public class Practice6 {
  public static void swap(int[] arr, int i, int j){
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
  }
  public static int helper(int[] arr, int low, int high){
    int pivot = arr[low];
    int st = low;
    int end = high;
    while(st <= end){
      while(st <= end && arr[st] <= pivot){
        st++;
      }
      while(st <= end && arr[end] > pivot){
        end--;
      }
      if(st < end){
        swap(arr, st, end);
      }
    }

    swap(arr, end, low);
    return end;
  }
  public static void quickSort(int[] arr, int low, int high){
    if(low < high){
      int pivIdx = helper(arr, low, high);

      quickSort(arr, low, pivIdx-1);
      quickSort(arr, pivIdx+1, high);
    }
  }
  public static void main(String[] args) {
    int[] arr = {12 , 2, 4, 2, 4, 23, 53};
    quickSort(arr, 0, arr.length-1);
    for(int i = 0; i<arr.length; i++){
      System.out.print(arr[i] + " ");
    }
  }
}
