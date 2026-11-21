package searching;

public class MedianOfTwoSortedArrays {
    public static void main(String[] args) {
        int[] a = {10,20,30,40,50,60};
        int[] b = {11,21,31,41};
        System.out.println(medianOf2(a,b));
        System.out.println(getMedian(a,b));
    }
    public static double medianOf2(int a[], int b[]) {
        // Code Here
        int n = a.length, m = b.length, i = 0, j = 0, k = 0;
        int[] result = new int[n+m];
        while(i < n && j < m){
            if(a[i] < b[j]){
                result[k++] = a[i++];
            }else{
                result[k++] = b[j++];
            }
            if(k >= (((m+n)/2)+1)){
                break;
            }
        }
        while(i < n){
            result[k++] = a[i++];
            if(k >= (((m+n)/2)+1)){
                break;
            }
        }
        while(j < m){
            result[k++] = b[j++];
            if(k >= (((m+n)/2)+1)){
                break;
            }
        }
        if((m+n)%2 != 0){
            return result[((m+n)/2)];
        }else{
            return (result[(m+n)/2] + result[((m+n)/2)-1])/2.0;
        }
    }
    static double getMedian(int[] a1, int[] a2){
        int n1 = a1.length, n2 = a2.length;
        if(n1 > n2){
            return getMedian(a2,a1);
        }
        int start = 0, end = n1;
        while(start <= end){
            int mid1 = start + (end-start)/2;
            int mid2 = (n1+n2+1)/2 - mid1;
            int min1 = (mid1 == n1)?Integer.MAX_VALUE:a1[mid1];
            int max1 = (mid1 == 0)?Integer.MIN_VALUE:a1[mid1-1];
            int min2 = (mid2 == n2)?Integer.MAX_VALUE:a2[mid2];
            int max2 = (mid2 == 0)?Integer.MIN_VALUE:a2[mid2-1];
            if(max1 <= min2 && max2 <= min1){
                if((n1+n2)%2 == 0){
                    return (Math.max(max1,max2)+Math.min(min1,min2))/2.0;
                }else{
                    return Math.max(max1,max2);
                }
            }else if(max1 > min2){
                end = mid1 -1;
            }else{
                start = mid1+1;
            }
        }
        return -1;
    }
}
