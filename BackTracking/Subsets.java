package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class Subsets{
    static  List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>>res=new ArrayList();
        List<Integer>list=new ArrayList();
        bt(nums,0,list,res);
        return res;
    }
    static void bt(int nums[],int idx,List<Integer>list,List<List<Integer>>res){
        if(idx==nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[idx]);
        bt(nums,idx+1,list,res);
        list.remove(list.size()-1);
        bt(nums,idx+1,list,res);
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        System.out.println(subsets(arr));
    }
}