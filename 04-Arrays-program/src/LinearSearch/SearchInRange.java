package LinearSearch;

public class SearchInRange {
    static void main(String[] args) {
        int[]arr={18,7,5,98,65,67,45};
        int target = 98;
        System.out.println(linearSearch(arr,target,0,2));
    }
    static int linearSearch(int[]arr,int target,int start,int end){
        if(arr.length==0){
            return -1;
        }
        for(int i=start;i<end;i++){
            int element = arr[i];
            if(element==target){
                return i;
            }
        }
        return -1;
    }
}
