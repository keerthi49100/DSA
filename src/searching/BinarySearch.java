package searching;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {10,15,20,20,20};
        System.out.println(binarySerach(arr,49));
        System.out.println(recursiveBinarySerach(arr,49,0, arr.length-1));
        System.out.println(findFirstOccurrence(arr,20));
        System.out.println(findLastOccurence(arr,20));
        System.out.println(countOccurences(arr,20));
        int[] binArray = {0,0,0,0,1,1,1,1};
        System.out.println(count1inBinarySortedArray(binArray));
        System.out.println(sqrt(49));
        System.out.println(searchInInfiniteArray(arr,20));
    }
    static int binarySerach(int[] arr, int target){
        int start = 0, end = arr.length-1;
        while(start <= end){
            int mid = start +(end-start)/2;
            if(arr[mid] == target){return mid;}
            if(arr[mid] < target){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return -1;
    }
    static int recursiveBinarySerach(int arr[], int target, int start, int end){
        if(start > end){return -1;}
        int mid = start + (end-start)/2;
        if(arr[mid] == target){
            return mid;
        }else if(arr[mid] < target){
            return recursiveBinarySerach(arr,target,mid+1,end);
        }else{
            return recursiveBinarySerach(arr,target,start,end-1);
        }
    }
    static int findFirstOccurrence(int[] arr, int target){
        int start = 0, end = arr.length-1, mid = 0;
        while(start <= end){
            mid = start + (end-start)/2;
            if(mid > 0 && arr[mid] == target && arr[mid-1] == arr[mid]){
                end = mid;
            }else if(arr[mid] == target){
                return mid;
            }else if(arr[mid] < target){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return -1;
    }
    static int findLastOccurence(int[] arr, int target){
        int start = 0, end = arr.length-1;
        while(start <= end){
            int mid = start + (end-start)/2;
            if(arr[mid] < target){
                start = mid+1;
            }else if(arr[mid] > target){
                end = mid-1;
            }else if(mid == arr.length-1 || arr[mid+1] != arr[mid]){
                return mid;
            }else{
                start = mid+1;
            }
        }
        return -1;
    }
    static int countOccurences(int[] arr, int target){
        int first = findFirstOccurrence(arr,target);
        if(first == -1){return -1;}
        int last = findLastOccurence(arr,target);
        return last - first + 1;
    }
    static int count1inBinarySortedArray(int[] arr){
        int start = 0, end = arr.length-1, n = arr.length;
        while(start <= end){
            int mid = start +(end-start)/2;
            if(arr[mid] == 0){
                start = mid+1;
            }else{
                if(mid == 0 || arr[mid-1] == 0){
                    return n-mid;
                }else{
                    end = mid-1;
                }
            }
        }
        return 0;
    }
    static int sqrt(int x){
        int start = 0, end = x, sqrt = -1;
        while(start <= end){
            int mid = start +(end-start)/2;
            int  product = mid*mid;
            if(product == x){
                return mid;
            }else if(product > x){
                end = mid-1;
            }else{
                start = mid+1;
                sqrt = mid;
            }
        }
        return sqrt;
    }
    static int searchInInfiniteArray(int[] arr, int x){
        if(arr[0] == x){return 0;}
        int i = 1;
        while(arr[i] < x){
            i = i*2;
        }
        if(arr[i] == x){return i;}
        return recursiveBinarySerach(arr,x,i/2+1,i-1);
    }
}
