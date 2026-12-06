import java.util.ArrayList;

public class AllSubsetsI {
    public List<String> subSets(String set) {
        List<String> result= new ArrayList<>();
        if(set==null){
            return result;
        }
        dfs(set,0,new StringBuilder(),result);
        return result;
    }
    public void dfs(String set,int index,StringBuilder sb,List<String> result){
        if(index==set.length()){// Write your solution here.
            result.add(sb.toString());
            return;
        }
        sb.append(set.charAt(index));
        dfs(set,index+1,sb,result);
        sb.deleteCharAt(sb.length()-1);

        dfs(set,index+1,sb,result);
    }
}
