package LinearSearch;

import java.util.Arrays;

public class Search2DArray {
    static void main(String[] args) {
        int arr[][] = {
                {99,78,67,78},
                {46,57},
                {78,97,35,68}
        };
        int target = 68;
        int[]ans=search(arr,target);
        System.out.println(Arrays.toString(ans));
    }
    static int []search(int[][]arr,int target){
        for(int row=0;row< arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                if(target==arr[row][col]){
                    return new int[]{row,col};
                }
            }
        }
        return new int[]{-1,-1};
    }
}
