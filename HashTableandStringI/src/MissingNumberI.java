public class MissingNumberI {
    public int missing(int[] array) {
        int n=arry.length+1;
        int xor=n;
        for(int i=0;i<array.length;i++){
            xor^=(i+1)^array[i];
        }
        return xor;// Write your solution here
    }
}
