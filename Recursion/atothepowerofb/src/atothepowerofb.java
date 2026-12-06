public class atothepowerofb {
    public long power(int a, int b) {
        if(a==1||b==0){
            return 1;
        }else if(b==1){
            return a;
        }
        long half=power(a,b/2);
        if(half%2==0){
            return half*half;
        }else{
            return half*half*a;
        }// Write your solution here
    }
}
