import java.util.ArrayDeque;

public class QueueByTwoStacks {
    private Deque<Integer> in;
    private Deque<Integer> out;
    public Solution() {
        in = new ArrayDeque<>();
        out= new ArrayDeque<>();// Write your solution here.
    }

    public Integer poll() {
        if(out.isEmpty()){
            while(!in.isEmpty()){
                out.offerFirst(in.pollFirst());
            }
        }
        return out.isEmpty() ? null : outpollFirst();
    }

    public void offer(int element) {
        in.offerFirst(element);
    }

    public Integer peek() {
        return out.isEmpty() ? null : outpollFirst();
    }

    public int size() {
        return in.size() + out.size();
    }

    public boolean isEmpty() {
        return in.isEmpty() && out.isEmpty();
    }
}

