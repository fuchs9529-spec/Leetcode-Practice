/*Given an array of integers, move all the 0s to the right end of the array.

The relative order of the elements in the original array does not need to be maintained.

Assumptions:

The given array is not null.
Examples:

        {1} --> {1}
        {1, 0, 3, 0, 1} --> {1, 3, 1, 0, 0} or {1, 1, 3, 0, 0} or {3, 1, 1, 0, 0}

 */


//1.
//NO 0---return
//2.tmp
  //  num=array.length-1;

public class Move0sToTheEndI {
    public int[] moveZero(int[] array) {
        int left=0;
        int right=array.length-1;
        while (left <= right) {
            if(array[left]!=0){
                left++;
            }else if(array[right]==0){
                right--;
            }else{
                int tmp= array[left];
                array[left]=array[right];
                array[right]=tmp;
                left++;
                right--;
                }
        }
        return array ;// Write your solution here
    }
}
