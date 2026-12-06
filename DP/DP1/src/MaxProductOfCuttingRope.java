public class MaxProductOfCuttingRope {
    public int maxProduct(int length) {
        int [] M=new int[length+1];
        M[0]=0;
        M[1]=1;
        for(int i=2;i<=length;i++){
            for(int j=1;j<i;j++){
                int Max=0;
                Max=Math.max(Max,Math.max(j,M[j])*(i-j));
            }
        }
        return M[length];// Write your solution here
    }
}
