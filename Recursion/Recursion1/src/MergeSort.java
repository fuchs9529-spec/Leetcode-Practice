/*Given an array of integers, sort the elements in the array in ascending order. The merge sort algorithm should be used to solve this problem.

Examples

{1} is sorted to {1}
{1, 2, 3} is sorted to {1, 2, 3}
{3, 2, 1} is sorted to {1, 2, 3}
{4, 2, -3, 6, 1} is sorted to {-3, 1, 2, 4, 6}
Corner Cases

What if the given array is null? In this case, we do not need to do anything.
        What if the given array is of length zero? In this case, we do not need to do anything.

 */
public class MergeSort {
    public int[] mergeSort(int[] array) {
        if (array == null || array.length == 0) {
            return array;
        }
        return sort(array, 0, array.length - 1);

        // Write your solution here
    }
    public int[] sort(int[] array, int left, int right) {
        if (left == right) {
            return new int[]{array[left]};
        }
        int mid = left + (right - left) / 2;
        int[] leftresult = sort(array, left, mid);
        int[] rightresult = sort(array, mid + 1, right);
        return mergetwoarray(leftresult, rightresult);
    }
    public int[]mergetwoarray(int[]left,int[]right){
        int[] result = new int[left.length+right.length];
        int i=0;
        int j=0;
        int index=0;
        while(i<left.length&&j<right.length){
            if(left[i]<right[j]){
                result[index]=left[i];
                i++;
            }else{
                result[index]=right[j];
                j++;
            }
            index++;
        }
        while(i<left.length){
            result[index]=left[i];
            i++;
            index++;

        }
        while(j<right.length){
            result[index]=right[j];
            j++;
            index++;
        }
        return result;
    }

}
