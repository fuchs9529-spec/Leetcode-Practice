import java.util.ArrayDeque;
import java.util.Deque;

public class RemoveAdjacentRepeatedCharactersIV {
    public String deDup(String input) {
        if(input==null||input.isEmpty()){
            return input;
        }
        char[] array=input.toCharArray();
        Deque<Character> stack= new ArrayDeque<>();
        int fast=0;
        while(fast<array.length){
            char curChar=array[fast];
            if(!stack.isEmpty()&&stack.peekFirst()==curChar){
                while(fast<array.length&&stack.peekFirst()==array[fast]){
                    fast++;
                }
                stack.pollFirst();
            }else{
                stack.offerFirst(curChar);
                fast++;
            }
        }
        int len=stack.size();
        for(int i=len-1;i>=0;i--){
           array[i]=stack.pollFirst();
        }
        return new String(array,0,len);// Write your solution here
    }
}
