package LinearSearch;

public class Main {
    static void main(String[] args) {
        int[]arr={2,6,4,7,9};
        int target = 4;
       // linearSearch(arr,target);
        System.out.println(linearSearch(arr,target));
    }
    static int linearSearch(int[]arr,int target){
        if(arr.length==0){
            return -1;
        }
        for(int i=1;i< arr.length;i++){
            int element = arr[i];
            if(element==target){
                return i;
            }
        }
        return -1;
    }
}
