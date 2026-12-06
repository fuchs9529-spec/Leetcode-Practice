public class ArrayHopperI {
    public boolean canJump(int[] array) {
        int n=array.length;
        boolean[] M = new boolean[n];
        M[n-1]=true;
        for(int i=n-2;i>=0;i--){
            for(int j=i+1;j<=i+array[i]&&j<n;j++){
                if(M[j]==true){
                M[i]=true;
                break;
                }
            }
        }
        return M[0];// Write your solution here
    }
}
