/*Given an unsorted integer array, find the subarray that has the greatest sum. Return the sum and the indices of the left and right boundaries of the subarray. If there are multiple solutions, return the leftmost subarray.

        Assumptions

The given array is not null and has length of at least 1.
Examples

{2, -1, 4, -2, 1}, the largest subarray sum is 2 + (-1) + 4 = 5.
The indices of the left and right boundaries are 0 and 2, respectively.

        {-2, -1, -3}, the largest subarray sum is -1.
        The indices of the left and right boundaries are both 1


Return the result in a array as [sum, left, right]

 */
public class QuizLargestSubArraySum {
    public int[] largestSum(int[] array) {
        int[] M=new int[array.length];
        M[0]=array[0];
        int globalMax=array[0];
        int globalleft=0;
        int globalright=0;
        int curleft=0];

       for(int i=1;i<array.length;i++){
           if (M[i - 1] < 0) {
               M[i] = array[i];
               curleft = i;
           } else {
               M[i] = M[i - 1] + array[i];
           }
           if (M[i] > globalMax) {
               globalMax = M[i];
               globalleft = curleft;
               globalright = i;
           }

           }
        return  new int[]{globalMax, globalleft, globalright};
       }// Write your solution here

    }

