//https://leetcode.com/problems/find-numbers-with-even-number-of-digits/description/
//1295. Find Numbers with Even Number of Digits


package LinearSearch;

public class NumContainEvenOrOdd {
    static void main(String[] args) {
        int[]nums = {12,345,2,6,75,577,67,689};
        System.out.println(findEven(nums));
    }
    static int findEven(int[]nums){
        int count = 0;
        for (int num : nums){
            if(even(num)){
                count++;
            }
        }
        return count;
    }
    static boolean even(int num){
        int numberofDigit = digit(num);

        return numberofDigit%2==0;
    }
    static int digit2(int num){
        if(num>0){
            num = num * -1;
        }
        return (int)(Math.log10(num))+1;
    }
    static int digit(int num){
        if(num>0){
            num = num * -1;
        }
        if(num==0){
            return -1;
        }
        int count=0;
        while (num>0){
            count++;
            num=num/10;
        }
        return count;
    }

}
