/*Search for a target number in a bitonic array, return the index of the target number if found in the array, or return -1.

A bitonic array is a combination of two sequence: the first sequence is a monotonically increasing one and the second sequence is a monotonically decreasing one.

        Assumptions:

The array is not null.
Examples:

array = {1, 4, 7, 11, 6, 2, -3, -8}, target = 2, return 5.

 */
public class SearchInBitonicArray {
    public int search(int[] array, int target) {
        if (array == null || array.length == 0) {
        return -1;
        }
        int peak=findPeak(array);
        int result=searchAesc(array,0,peak,target);
        if(result!=-1){
            return result;
        }
        result=searchDesc(array, peak + 1, array.length - 1, target);
        return result;
    }




    public int findPeak(int[] array) {
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (array[mid] < array[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }

        }
        return left;// Write your solution here
    }
    private int searchAesc(int[]array,int left,int right,int target){

        while(left<=right){
            int mid=left+(right-left)/2;
            if(array[mid]<target){
                left=mid+1;
            }else if (array[mid]==target){
                return mid;
            }else{
                right=mid-1;
            }
        }
        return -1;
    }
    private int searchDesc(int[]array,int left,int right,int target){
        while(left<=right){
            int mid=left+(right-left)/2;
            if(array[mid]<target){
                right=mid-1;
            }else if(array[mid]==target){
                return mid;
            }else{
                left=mid+1;
            }
        }
        return -1;
    }
}
