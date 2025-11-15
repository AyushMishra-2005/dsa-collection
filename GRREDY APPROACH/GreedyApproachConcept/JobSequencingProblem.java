package GreedyApproachConcept;

import java.util.*;

public class JobSequencingProblem {
    static class job{
        int deadline;
        int profit;
        int id;  //0(A) , 1(B) , 2(C)
        public job(int deadline, int profit, int id){
            this.deadline = deadline;
            this.profit = profit;
            this.id = id;
        }
    }
    public static void main(String[] args) {
        int[][] arr = {{4,20},{1,10},{1,40},{1,30}};

        ArrayList<job> jobs = new ArrayList<>(); 

        for(int i = 0; i<arr.length; i++){
            jobs.add(new job(arr[i][0], arr[i][1] , i));
        }

        Collections.sort(jobs, (obj1 , obj2) -> obj2.profit - obj1.profit); // sort the objects in descending order

        ArrayList<Integer> list = new ArrayList<>();

        int time = 0;
        for(int i = 0; i<jobs.size(); i++){
            job currJob = jobs.get(i);
            if(currJob.deadline > time){
                time++;
                list.add(currJob.id);
            }
        }
        System.out.println("Max jobs are : "+list.size());
        System.out.println(list);


        
    }
}











































