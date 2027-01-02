import java.util.*;

class CombinationSum {

    static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>res=new ArrayList<>();
        List<Integer>list=new ArrayList<>();
        bt(candidates,target,0,list,res);
        return res;
    }

    static void bt(int cand[],int target,int start,List<Integer>list,List<List<Integer>>res){
        if(target==0){
            res.add(new ArrayList<>(list));
            return;
        }
        if(target<0){
            return;
        }
        for(int i=start;i<cand.length;i++){
            list.add(cand[i]);
            bt(cand,target-cand[i],i,list,res);
            list.remove(list.size()-1);
        }
    }

    public static void main(String[] args) {
        int candidates[]={1,2,3,4};
        int target=3;
        System.out.println(combinationSum(candidates,target));
    }
}