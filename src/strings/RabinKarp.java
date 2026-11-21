package strings;

public class RabinKarp {
    public static void main(String[] args) {
        patternMatching("fxtlsgypsfa","tlsgyp");
    }
    static void patternMatching(String text, String pattern){
        int n = text.length(), m = pattern.length();
        int h = 1, q = 2147483629, d= 27;
        for(int i = 1; i <= m-1; i++){
            h = (h*d)%q;
        }
        int p = 0, t = 0;
        for(int i = 0; i < m; i++){
            p = (p*d + pattern.charAt(i))%q;
            t = (t*d + text.charAt(i))%q;
        }
        for(int i = 0; i <= n-m; i++){
            if(p == t){
                int j = 0;
                for(j = 0; j < m; j++){
                    if(text.charAt(i+j) != pattern.charAt(j)){
                        break;
                    }
                }
                if(j == m){
                    System.out.println(i);
                }
            }
            if(i < n-m){
                t = (d*(t-text.charAt(i)*h)+text.charAt(i+m))%q;
                if(t < 0){
                    t = t+q;
                }
            }
        }
    }
    static int findLargestPrime(int val){
        while(val > 19){
            if(isPrime(val)){
                System.out.println(val);
                return val;
            }
            val--;
        }
        return 19;
    }
    static boolean isPrime(int n){
        if(n == 1){return false;}
        if(n == 2 || n == 3){return true;}
        if(n%2 == 0 && n %3 == 0){return false;}
        for(int i = 5; i*i < n; i+=6){
            if(n%i == 0 || (n%(i+2) == 0)){return false;}
        }
        return true;
    }
}
