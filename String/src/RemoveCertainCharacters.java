import java.util.ArrayList;

public class RemoveCertainCharacters {
    public String remove(String input, String t) {
        char[] array=input.toCharArray();
        Set<Character> set=buildSet(t);

        int slow=0;
        for(int fast=0;fast<array.length;fast++){
            if(!set.contains(array[fast])){
                array[slow]=array[fast];
                slow++;

            }else{
            }
        }
        return new String(array,0,slow);
        // Write your solution here
    }
    private Set<Character> buildSet(String t) {
        Set<Character> set = new HashSet<>();
        for (int i = 0; i < t.length(); i++) {
            set.add(t.charAt(i));
        }
        return set;
    }

}
