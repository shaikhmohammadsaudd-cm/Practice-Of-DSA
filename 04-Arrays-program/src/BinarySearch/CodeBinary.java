package BinarySearch;

public class CodeBinary {
    static void main(String[] args) {
        int[]arr={3,5,7,9,11,14,17,19,21};
        int target = 3;
        System.out.println(BinarySearch(arr,target));
    }
    static int BinarySearch(int []arr,int target){
        int start = 0;
        int end = arr.length-1;
        while (start<=end){
            int mid = start+(end-start)/2;
            if(arr[mid]>target){
                end=mid-1;
            }else if (arr[mid]<target){
                start=mid+1;
            }else {
                return mid;
            }
        }
        return  -1;
    }
}
