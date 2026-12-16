package BinarySearch;

public class Celling {
    static void main(String[] args) {
        int[] arr = {2,3,5,9,14,16,18};
        System.out.println(find(arr,15));
    }
    static int find(int[]arr,int target){
        int start = 0;
        int end = arr.length;
        while (start <= end){
            int mid = start + (end - start) /2;
            if (arr[mid] > target){
                end = mid - 1;
            }else if (arr[mid] < target){
                start = mid + 1;
            }else {
                return arr[mid];
            }
        }
        return arr[end];
    }
}
