package BinarySearch;
public class CheckIsSorted {
    static void main(String[] args) {
        int[]arr={5,4,3,2,1};

        for (int i=0;i< arr.length;i++){
            if (arr[i]<arr[i+1]){
                System.out.println("is sorted");
                break;
            }else if(arr[i]>arr[i=1]) {
                System.out.println("is  sorted");
                break;
            }else {
                System.out.println("is not sorted");
                break;
            }
        }
    }
}
