/*
Given an unsorted integer array, find the subarray that has the greatest sum. Return the sum.

Assumptions

The given array is not null and has length of at least 1.
Examples

{2, -1, 4, -2, 1}, the largest subarray sum is 2 + (-1) + 4 = 5

{-2, -1, -3}, the largest subarray sum is -1
 */

public class LargestSubArraySum {
    public int largestSum(int[] array) {
        int[] M=new int[array.length];
        M[0] = array[0];
        int globalMax = array[0];
        for(int i=1;i<array.length;i++){
            if (M[i-1]>0) {
                M[i] = M[i - 1] + array[i];
            }else if(M[i-1]<=0){
                M[i]=array[i];
            }
            globalMax=Math.max(M[i],globalMax);
        }

        return globalMax;
              /*i=array.length-1;
        cur   2  1 5 3 4
        left  0  0 0 0 0
        right 0  1 2 3 4
                 1 5 5 5
                 0 0 0 0
                 1 2 2 2
    // Write your solution here
    */
    }

}
