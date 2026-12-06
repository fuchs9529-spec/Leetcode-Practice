public class AllValidPermutationsOfParenthesesI {
    public List<String> validParentheses(int n) {
        List<String> result = new ArrayList<>();
        if(n<=0){
            return result;
        }
        dfs(n,0,0,new StringBuilder(),result);
        return result;// Write your solution here
    }
    public void dfs(int n,int l,int r,StringBuilder solution,List<String> result){
        if(l==n&&r==n){
            result.add(solution.toString());
            return;
        }
        //1.add left
        if(l<n){
            solution.append('(');
            dfs(n,l+1,r,solution,result);
            solution.deleteCharAt(solution.length()-1);
        }
        //2.add right
        if(r<l){
            solution.append(')');
            dfs(n,l,r+1,solution,result);
            solution.deleteCharAt(solution.length()-1);
        }
    }
}
