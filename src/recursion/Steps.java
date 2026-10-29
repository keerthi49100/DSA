package recursion;

public class Steps {
    public static void main(String[] args) {
        System.out.println(steps(41,0));
    }
    static int steps(int n, int count){
        if(n == 0){return count;}
        if(n%2 == 0){
            n=n/2;
        }else{
            n = n-1;
        }
        return steps(n,count+1);
    }
}
