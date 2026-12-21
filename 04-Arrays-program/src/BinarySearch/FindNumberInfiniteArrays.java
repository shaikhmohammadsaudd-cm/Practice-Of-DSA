package BinarySearch;

public class FindNumberInfiniteArrays {
    static void main(String[] args) {
        int[]nums = {2,3,4,5,7,8,10,11,12,15,20,23,30,31};
        int target = 15;
        System.out.println(find(nums,target));
    }
    static int find(int[]nums,int target) {
        int start = 0;
        int end = 1;

        while (target > nums[end]) {
            int temp = end + 1;
            end = end + (end - start + 1) * 2;
            start = temp;
        }
       return bineary(nums, target, start, end);
    }
    private static int bineary(int[] nums, int target, int start, int end) {
        while (start <= end){
            int mid = start + (end - start) /2;
            if (nums[mid] < target){
                start = mid + 1;
            }else if (nums[mid] > target){
                end = mid - 1;
            }else {
                return mid;
            }
        }
        return -1;
    }
}
