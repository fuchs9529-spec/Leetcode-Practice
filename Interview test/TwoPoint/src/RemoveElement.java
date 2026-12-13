/*Given an array and a value, remove all instances of that value in place and return a new array left elements. The order of elements can not be changed.

Examples
Input:     [1,2,3,1]
value:      1
Output:   [2,3]

 */

public class RemoveElement {
    public int[] removeElement(int[] input, int value) {
        int slow=0;
        for(int fast=0;fast<input.length;fast++){
            if(input[fast]!=value){
                input[slow]=input[fast];
                slow++;
            }

        }// Write your solution here
        return Arrays.copyOf(input, slow)
    }
}
