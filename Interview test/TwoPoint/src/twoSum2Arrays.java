/*Given two arrays A and B, determine whether or not
there exists a pair of elements, one drawn from each array,
that sums to the given target number.

  Assumptions

The two given arrays are not null and have length of at least 1
        Examples

                A = {3, 1, 5}, B = {2, 8}, target = 7,
                return true(pick 5 from A and pick 2 from B)

A = {1, 3, 5}, B = {2, 8}, target = 6, return false

 */
public class twoSum2Arrays {
    public boolean existSum(int[] a, int[] b, int target) {
        Set<Integer> set = new HashSet<>();

        for (int i=0;i<b.length;i++) {
            set.add(b[i]);
        }
        for (int j=0;j<a.length;j++) {
            if (set.contains(target-a[j])) {
                return true;
            }
        }
        return false;
    }
}
/*下一步：第 3 层挑战

面试官追问："如果不允许用额外空间呢？"

回到之前的提示：先把 A 和 B 都排序，然后用两个指针，一个从 A 的最小端开始，一个从 B 的最大端开始。

想清楚三件事再写：

当前和 > target，移动哪个指针？
当前和 < target，移动哪个指针？
循环什么时候结束？

 */
public boolean existSum(int[] a, int[] b, int target) {

}
