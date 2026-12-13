package LinearSearch;

public class SearchMin {
    static void main(String[] args) {
        int[] arr = {18, 7, 5, 98, 65, 67, 45};
        System.out.println(min(arr));
    }

    static int min(int[] arr) {
        int ans = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < ans) { // for maximum value condition well bee if(arr[i]>ans)
                ans = arr[i];
            }
        }
        return ans;
    }
}