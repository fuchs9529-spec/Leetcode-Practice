public class SortWith2Stacks {
    public void sort(LinkedList<Integer> s1) {
        LinkedList<Integer> s2 = new LinkedList<Integer>();
        // 1. 插入排序：s2 始终保持 栈顶最大
        while (!s1.isEmpty()) {
            int tmp = s1.pop();
            // s2 顶上比 tmp 大的，全部搬回 s1 暂存
            while (!s2.isEmpty() && s2.peek() > tmp) {
                s1.push(s2.pop());
            }
            s2.push(tmp);
        }
        // 2. 倒回 s1：顺序翻转，变成栈顶最小
        while (!s2.isEmpty()) {
            s1.push(s2.pop());
        }// Write your solution here.

    }
}
