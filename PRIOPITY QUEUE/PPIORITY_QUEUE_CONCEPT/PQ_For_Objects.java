import java.util.*;

public class PQ_For_Objects {
    static class Student implements Comparable<Student>{
        String name;
        int rank;
        public Student(String name , int rank){
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student obj2){
            return this.rank - obj2.rank;    
        }
    }
    public static void main(String[] args) {

        System.out.println("Printing the details in default order: ");
        PriorityQueue<Student> Students1 = new PriorityQueue<>();
        Students1.add(new Student("Ayush", 4));
        Students1.add(new Student("Pratyush", 2));
        Students1.add(new Student("Kundan", 5));
        Students1.add(new Student("Ankita", 1));
        Students1.add(new Student("Kavya", 3));

        while(Students1.size() != 0){
            System.out.println("Name -> "+ Students1.peek().name + " and rank -> " + Students1.peek().rank);
            Students1.remove();
        }


        System.out.println("Printing the details in reversed order: ");
        PriorityQueue<Student> Students2 = new PriorityQueue<>(Comparator.reverseOrder());
        Students2.add(new Student("Ayush", 4));
        Students2.add(new Student("Pratyush", 2));
        Students2.add(new Student("Kundan", 5));
        Students2.add(new Student("Ankita", 1));
        Students2.add(new Student("Kavya", 3));

        while(Students2.size() != 0){
            System.out.println("Name -> "+ Students2.peek().name + " and rank -> " + Students2.peek().rank);
            Students2.remove();
        }
    }
}









































