/* Creating inboilt PriorityQueue in java */

import java.util.*;
public class PqInJAVA {
    public static void main(String[] args) {

        // the priority is form low to high
        PriorityQueue<Integer> pq1 = new PriorityQueue<>();
        pq1.add(3);
        pq1.add(2);
        pq1.add(5);
        pq1.add(1);
        pq1.add(6);

        System.out.println("Printing values of pq1: ");
        System.out.println(pq1);
        while(pq1.size() != 0){
            System.out.println(pq1.remove());
        }


        // the priority is form high to low
        PriorityQueue<Integer> pq2 = new PriorityQueue<>(Comparator.reverseOrder());
        pq2.add(3);
        pq2.add(2);
        pq2.add(5);
        pq2.add(1);
        pq2.add(6);

        System.out.println("Printing values of pq2: ");
        System.out.println(pq2);
        while(pq2.size() != 0){
            System.out.println(pq2.remove());
        }
    }
}







































