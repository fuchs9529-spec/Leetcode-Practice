public class FindMinimum {
    public int min(int[] array) {
        if(array == null || array.length == 0 ){
            return 0 ;
        }
        int min =array[0];
        for (int i=1 ; i < array.length ; i++){
            if(array[i]<min){
                min=array[i];
            }
        }// Write your solution here
        return min;
    }

}
