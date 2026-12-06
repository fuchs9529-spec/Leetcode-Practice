public class mergeSort{
    public int[] mergeSort(int[] array) {

        int n=array.length;
        int left=0;
        int right=array.length-1;
        int mid=left+(right-left)/2;
        if(left==right){
            return new int[]{ array[left] };
        }
        int[] leftresult=mergeSort(array,0,mid);
        int[] rightresult=mergeSort(array,mid+1,right);
        return mergetwoarray(leftresult,rightresult);
        // Write your solution here
    }
    public int[]mergetwoarray(int[]left,int[]right){
        int[] result = new int[left.length+right.length];
        int i=0;
        int j=0;
        int index=0;
        while(i<left.length&&j<right.length){
            if(left[i]<right[j]){
                result[index]=left[i];
                i++;
            }else{
                result[index]=right[j];
                j++;
            }
            index++;
        }
        while(i<left.length){
            result[index]=left[i];
            i++;
            index++;

        }
        while(j<right.length){
            result[index]=right[j];
            j++;
            index++;
        }
        return result;
    }

}
