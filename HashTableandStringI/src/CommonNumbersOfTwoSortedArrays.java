public class CommonNumbersOfTwoSortedArrays {
    public List<Integer> common(int[] A, int[] B) {
        List<Integer> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < A.length && j < B.length) {
            if (A[i] == B[j]) {
                result.add(A[i]);
                i++;
                j++;
            } else if (A[i] < B[j]) {
                i++;
            } else {
                j++;
            }
        }
        return result;// Write your solution here
    }
}
