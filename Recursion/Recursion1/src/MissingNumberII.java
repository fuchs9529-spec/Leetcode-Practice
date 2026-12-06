public class MissingNumberII {
    public int missing(int[] array) {
        int left = 0;
        int right = array.length - 1;
        int result = array.length + 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (array[mid] != mid + 1) {
                result = mid + 1;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return result;
    }
}
