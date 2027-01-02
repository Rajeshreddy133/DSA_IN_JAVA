package BackTracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Subsets2 {

    static List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>>res=new ArrayList<>();
        List<Integer>list=new ArrayList<>();
        Arrays.sort(nums);
        bt(nums,0,list,res);
        return res;
    }

    static void bt(int nums[],int idx,List<Integer>list,List<List<Integer>>res){
        if(idx==nums.length){
            if(!res.contains(list)){
                res.add(new ArrayList<>(list));
            }
            return;
        }
        list.add(nums[idx]);
        bt(nums,idx+1,list,res);
        list.remove(list.size()-1);
        bt(nums,idx+1,list,res);
    }
    public static void main(String[] args) {
        int nums[]={2,2,3,4,1};
        System.out.println(subsetsWithDup(nums));
    }
}

