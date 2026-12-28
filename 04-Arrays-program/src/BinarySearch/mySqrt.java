package BinarySearch;

public class mySqrt {
    static void main(String[] args) {
        System.out.println(sqrt(13));
    }
    static int sqrt(int x){
        int strat = 0;
        int end = x;
        int Sqrt = 0;
        while (strat <= end){
            int mid = strat + (end - strat)/2;
            if (mid<=x/mid){
                Sqrt = mid;
                strat = mid+1;
            }else {
                end = mid -1;
            }
        }
        return Sqrt;
    }
}
