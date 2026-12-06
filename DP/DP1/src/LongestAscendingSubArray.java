public class LongestAscendingSubArray {
    public int longest(int[] array){
        if(array.length==0){
            return 0;
        }
        int cur=1;
        int max=1;
        for(int i=0;i<array.length;i++){
            if(array[i]>=array[i-1]){
                cur++;
                max=Math.max(cur,max);
            }else{
                cur=1;
            }
        }
        return max;
    }
}
