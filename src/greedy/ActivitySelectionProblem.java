package greedy;

import java.util.Arrays;

public class ActivitySelectionProblem {
    public static void main(String[] args) {
        Activity[] activities = {new Activity(12,25), new Activity(10,20), new Activity(20,30)};
        System.out.println(maxActivity(activities));
    }
    public static int maxActivity(Activity[] activities){
        Arrays.sort(activities,(a,b)->Integer.compare(a.end,b.end));
        int maxActivity = 1;
        Activity prev = activities[0];
        for(int i = 1; i < activities.length; i++){
            if(activities[i].start >= prev.end){
                maxActivity++;
                prev = activities[i];
            }
        }
        return maxActivity;
    }
}
class Activity{
    int start, end;
    public Activity(int start, int end){
        this.start = start;
        this.end = end;
    }
}
