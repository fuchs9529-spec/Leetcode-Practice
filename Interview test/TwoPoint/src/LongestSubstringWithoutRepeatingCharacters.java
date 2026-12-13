/*Given a string, find the longest substring without
any repeating characters and return the length of it.
The input string is guaranteed to be not null.


For example, the longest substring without repeating letters for "bcdfbd" is "bcdf",
we should return 4 in this case.
 */
public class LongestSubstringWithoutRepeatingCharacters {
    public int longest(String input) {
        char[] array = input.toCharArray();
        Set<Character> set = new HashSet<>();
        int slow = 0;
        int fast = 0;
        int max = 0;
        while (fast < array.length) {
            if(set.contains(array[fast])==false){
                set.add(array[fast]);
                fast++;
                max=Math.max(max, fast - slow);
            }else if(set.contains(array[fast])==true){
                set.remove(array[slow]);
                slow++;

            }
        }
        return max;// Write your solution here
    }
}
