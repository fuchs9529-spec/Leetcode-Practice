public class Sum2Darray {
    public int sum(int[][] array) {
        int sum =0;
        for(int i=0;i<=array.length -1;i++){
            for(int j=0;j<=array[i].length -1;j++){

                sum += array[i][j];
            }
        }
        return sum;// Write your solution here
    }
}
