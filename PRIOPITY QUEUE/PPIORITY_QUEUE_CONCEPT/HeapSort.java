/* Sort an array by heap sort algorithm */

public class HeapSort {
    static class Heap{
        
        public void heapSort(int[] arr){
            int n = arr.length;
            for(int i = n/2; i>=0; i--){
                heapify(arr,i, arr.length);
            }

            for(int i = n-1; i>0; i--){
                swap(arr, 0, i);
                heapify(arr, 0, i);
            }

        }


        private void swap(int[] list , int a, int b){
            int temp = list[a];
            list[a] = list[b];
            list[b] = temp;
        }
        private void heapify(int[] list,int idx, int size){
            int left = 2*idx + 1;
            int right = 2*idx + 2;
            int maxIdx = idx;

            if(left < size && list[maxIdx]<list[left]){
                maxIdx = left;
            }

            if(right < size && list[maxIdx]<list[right]){
                maxIdx = right;
            }

            if(idx != maxIdx){
                swap(list, maxIdx, idx);
                heapify(list ,maxIdx, size);
            }
        }


    
    }
    public static void main(String[] args) {
        Heap hp = new Heap();
        int[] list = {1,2,4,5,3};
        hp.heapSort(list);
        for(int i = 0; i<list.length; i++){
            System.out.println(list[i]);
        }
        
    }
}












































