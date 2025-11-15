/* Creating the function of the min heap */

import java.util.*;
class myPQ{
    ArrayList<Integer> list;
    public myPQ(){
        list = new ArrayList<>();
    }

    // Inserting an element to a heap
    public void insert(int data){  // O(log n)
        list.add(data);

        int child = list.size() - 1;
        int par = (child - 1)/2;

        while(list.get(child) < list.get(par)){
            int temp = list.get(par);
            list.set(par, list.get(child));
            list.set(child, temp);

            child = par;
            par = (child - 1)/2;
        }
    }


    // finding peek element of a priority queue
    public int peek(){
        if(list.size() == 0){
            return -1;
        }
        return list.get(0);
    }


    // displaying the priority queue
    public void display(){
        for(Integer v : list){
            System.out.println(v);
        }
    }



    /* Code to remove an element from a priority queue */
    public int remove(){

        // swapped the first and last element of the list
        swap(list, 0, list.size()-1);

        // removing the smallest element of the list from the last index
        int last = list.remove(list.size() - 1);

        // calling heapify function
        heapify(0);

        return last;

    }
    private void swap(ArrayList<Integer> list, int a, int b){
        int temp = list.get(a);
        list.set(a, list.get(b));
        list.set(b, temp);
    }
    private void heapify(int idx){
        int left = (2*idx + 1);
        int right = (2*idx + 2);
        int minIdx = idx;

        if(left < list.size() && list.get(minIdx)>list.get(left)){
            minIdx = left;
        }

        if(right < list.size() && list.get(minIdx)>list.get(right)){
            minIdx = right;
        }

        if(minIdx != idx){
            swap(list, idx, minIdx);
            heapify(minIdx);
        }
    }


    // Checking weather the heap is empty or not
    public boolean isEmpty(){
        return list.size() == 0;
    }

    // Size of the priority queue
    public int size(){
        return list.size();
    }
}

public class InsertInPQ {
    public static void main(String[] args) {
        myPQ pq = new myPQ();
        pq.insert(3);
        pq.insert(7);
        pq.insert(2);
        pq.insert(5);
        pq.insert(1);


        pq.remove();

        pq.display();
        System.out.println("Minimum element of the pq is: "+pq.peek());
    }
}














































