package recursion;

public class DigitsProduct {
    public static void main(String[] args) {
        System.out.print(productOfDigits(49));
    }
    static int productOfDigits(int n){
        if(n < 10){return n;}
        return n%10 * productOfDigits(n/10);
    }

}
