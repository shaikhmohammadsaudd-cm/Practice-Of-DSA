package BinarySearch;
import java.util.Arrays;
public class JoinToArrays {
    static void main(String[] args) {
        int[]nums1 = {1,3};
        int[]nums2 = {2};

        join(nums1,nums2);
    }
    static void join(int[]nums1,int[]nums2){
        int[]combine = new int[nums1.length + nums2.length];

        for (int i = 0; i < nums1.length; i++) {
            combine[i] = nums1[i];
        }
        for (int i = 0; i < nums2.length; i++) {
            combine[nums1.length+i] = nums2[i];
        }
        Arrays.sort(combine);
        System.out.println(Arrays.toString(combine));

    }
}
