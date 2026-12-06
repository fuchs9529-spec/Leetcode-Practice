public class KClosestInSortedArray {
    public int[] kClosest(int[] array, int target, int k) {
        if (k == 0) {
            return new int[0];
        }
        int left = 0;
        int right = array.length - 1;
        while (left < right - 1) {
            int mid = left + (right - left) / 2;
            if (array[mid] <= target) {
                left = mid;
            } else {
                right = mid;
            }
        }
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            if (left < 0) {
                result[i] = array[right++];
            } else if (right >= array.length) {
                result[i] = array[left--];
            } else if (target - array[left] <= array[right] - target) {
                result[i] = array[left--];
            } else {
                result[i] = array[right++];
            }
        }
        return result;
    }
}
