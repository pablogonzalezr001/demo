package com.example.demo.streams;

public class Solution {
    // -----------------------------------------------------------
    // 1. that, given an array A of N integers, returns the smallest positive integer (greater than 0) that does not occur in A.
    //
    //For example, given A = [1, 3, 6, 4, 1, 2], the function should return 5.
    //
    //Given A = [1, 2, 3], the function should return 4.
    //
    //Given A = [−1, −3], the function should return 1.
    //
    //Write an efficient algorithm for the following assumptions:
    //
    //N is an integer within the range [1..100,000];
    //each element of array A is an integer within the range [−1,000,000..1,000,000].
    // -----------------------------------------------------------
    public int solution(int[] A) {
        boolean[] present = new boolean[A.length + 1];

        for (int num : A) {
            if (num > 0 && num <= A.length) {
                present[num] = true;
            }
        }

        for (int i = 1; i <= A.length; i++) {
            if (!present[i]) {
                return i;
            }
        }

        return A.length + 1;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] A1 = {1, 3, 6, 4, 1, 2};
        System.out.println(sol.solution(A1)); // Output: 5

        int[] A2 = {1, 2, 3};
        System.out.println(sol.solution(A2)); // Output: 4

        int[] A3 = {-1, -3};
        System.out.println(sol.solution(A3)); // Output: 1
    }
}
