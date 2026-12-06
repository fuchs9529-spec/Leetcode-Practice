public class SelectionSort {
    public int[] solve(int[] array) {

        int n = array.length;
        for(int i=0;i<n-1;i++){
            int globalmin=i;
            for(int j=i+1;j<n;j++){
                if(array[j]<array[globalmin]){
                    globalmin=j;
                }
            }
            int temp=a[i];
            a[i]=a[globalmin];
            a[globalmin]=temp;
        }
        return array;// Write your solution here
    }
}
