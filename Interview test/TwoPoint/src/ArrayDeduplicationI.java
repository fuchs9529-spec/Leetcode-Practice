/*Given a sorted integer array, remove duplicate elements. For each group of elements with the same value keep only one of them. Do this in-place, using the left side of the original array and maintain the relative order of the elements of the array. Return the array after deduplication.

        Assumptions

The array is not null
Examples

{1, 2, 2, 3, 3, 3} → {1, 2, 3}

 */
public class ArrayDeduplicationI {
    public int[] dedup(int[] array) {
        if (array == null || array.length <= 1) {
            return array;
        }
        int slow=1;
        for(int fast=1;fast<array.length;fast++){
            if(array[fast]!=array[slow-1]){
                array[slow]=array[fast];
                slow++;
            }
        }
        return  Arrays.copyOf(array, slow);// Write your solution here
    }
}
