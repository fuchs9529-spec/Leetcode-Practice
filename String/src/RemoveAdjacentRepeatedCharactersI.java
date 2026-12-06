public class RemoveAdjacentRepeatedCharactersI {
    public String deDup(String input) {
        if(input==null||input.isEmpty()){
            return input;
        }
        char[] array =input.toCharArray();
        int slow=0;
        for (int fast=0;fast<array.length;fast++){
            if(slow>0&&array[fast]==array[slow-1]){
                continue;
            }
            array[slow++]=array[fast];
        }
        return new String(array,0,slow);// Write your solution here
    }
}
