//Heapify an unsorted array to min heap.
public class Heapify {

        public int[] heapify(int[] array) {
            if (array == null || array.length <= 1) {
                return array;
            }
            int n = array.length;
            for (int i = n / 2 - 1; i >= 0; i--) {   // 从最后一个非叶子节点往前
                siftDown(array, i, n);
            }
            return array;
        }

        private void siftDown(int[] array, int i, int n) {
            while (2 * i + 1 < n) {                  // 至少有左孩子
                int left = 2 * i + 1;
                int right = 2 * i + 2;
                int smaller = left;
                if (right < n && array[right] < array[left]) {
                    smaller = right;                     // 选较小的孩子
                }
                if (array[i] <= array[smaller]) {
                    break;                               // 已经比两个孩子都小，停
                }
                swap(array, i, smaller);
                i = smaller;                           // 跟着往下走
            }
        }

        private void swap(int[] array, int a, int b) {
            int tmp = array[a];
            array[a] = array[b];
            array[b] = tmp;
        }
}
