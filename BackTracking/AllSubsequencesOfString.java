package BackTracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AllSubsequencesOfString {
    static List<String> powerSet(String s) {
        List<String>res=new ArrayList<>();
        bt(s,"",0,res);
        Collections.sort(res);
        return res;
    }

    static void bt(String s,String curr,int idx,List<String>res){
        if(idx==s.length()){
            res.add(curr);
            return;
        }
        bt(s,curr+s.charAt(idx),idx+1,res);
        bt(s,curr,idx+1,res);
    }
    public static void main(String[] args) {
        String s="abc";
        System.out.println(powerSet(s));
    }
}
