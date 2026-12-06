package greedy;

import java.util.Arrays;

public class JobSequencingProblem {
    public static void main(String[] args) {
        Job[] jobs = {new Job(0,4,50), new Job(1,1,5), new Job(2,1,20), new Job(3,5,10), new Job(4,5,80)};
        System.out.println(jobSequencing(jobs));
    }
    public static int jobSequencing(Job[] jobs){
        Arrays.sort(jobs);
        //System.out.println(Arrays.toString(jobs));
        int maxDeadline = -1, maxProfit = 0;
        for(int i = 0; i < jobs.length;i++){
            maxDeadline = Math.max(maxDeadline,jobs[i].deadline);
        }
        Integer[] profit = new Integer[maxDeadline];
        for(int i = 0; i < jobs.length; i++){
            int j = jobs[i].deadline-1;
            while(j >= 0 && profit[j] != null){
                j--;
            }
            if(j < 0){continue;}
            profit[j] = jobs[i].profit;
        }
        for(Integer p : profit){
            if(p != null){
                maxProfit += p;
            }
        }
        return maxProfit;
    }
}
class Job implements Comparable<Job>{
    int deadline, profit, jobNumber;
    public Job(int jobNumber, int deadline, int profit){
        this.jobNumber = jobNumber;
        this.deadline = deadline;
        this.profit = profit;
    }

    @Override
    public int compareTo(Job j) {
        return Integer.compare(j.profit,this.profit);
    }
    public String toString(){
        return String.valueOf(profit+" ");
    }
}