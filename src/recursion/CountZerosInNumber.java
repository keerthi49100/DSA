package recursion;

public class CountZerosInNumber {
    public static void main(String[] args) {
        System.out.println(countZeros(494001 ,0));
    }
    static int countZeros(int n, int count){
        if(n == 0){return count;}
        if(n%10 == 0){
            count = count+1;
        }
        return countZeros(n/10,count);
    }
}
