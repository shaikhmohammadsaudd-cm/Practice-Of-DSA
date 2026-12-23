package BinarySearch;

public class FindPivot {
    static void main(String[] args) {
        int[]arr = {2,4,5,9,7,2,1};
        int ans = findPivot(arr);
        System.out.println(ans);
    }
    static int findPivot(int[]arr){
        int satrt = 0;
        int end = arr.length-1;
        while (satrt <= end){
            int mid = satrt + (end - satrt) /2;
            if (arr[mid] > end && arr[mid] > arr[mid+1]){
                return arr[mid];
            }
            if (arr[mid] < satrt && arr[mid] < arr[mid-1]){
                return arr[mid-1];
            }
            if (arr[mid] <= arr[satrt]){
                end = mid - 1;
            }else {
                satrt = mid;
            }
        }
        return -1;
    }
    static int find(int[]arr){
        int start = 0;
        int end = arr.length-1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > end && arr[mid] > arr[mid+1]){
                return arr[mid];
            }
            if(arr[mid] < start && arr[mid] < arr[mid-1]){
              return arr[mid-1];
            }
            if (arr[mid]<=arr[start]){
                end = mid -1;
            }else {
                start = mid + 1;
            }
        }
        return -1;
    }
}
